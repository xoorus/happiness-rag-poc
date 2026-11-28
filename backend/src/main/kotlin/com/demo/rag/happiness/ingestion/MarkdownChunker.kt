package com.demo.rag.happiness.ingestion

class MarkdownChunker {

    fun split(markdown: String): List<Section> {
        val sections = mutableListOf<Section>()
        // Pile des titres en cours : headings[0] = titre ##, headings[1] = titre ###, etc.
        // Vide avant le premier ## : on est alors dans l'introduction du document.
        val headings = mutableListOf<String>()
        val currentLines = mutableListOf<String>()

        fun closeCurrentSection() {
            val content = currentLines.joinToString("\n").trim()
            // Une section sans texte (titre seul, introduction vide) n'apporte rien à la recherche
            if (content.isNotEmpty()) {
                // toList() : copie de la pile, sinon toutes les sections partageraient la même liste
                sections.add(Section(headings.toList(), content))
            }
            currentLines.clear()
        }

        for (line in markdown.lines()) {
            // "# Titre" : titre du document, pas du contenu
            if (DOCUMENT_TITLE.matches(line)) continue

            val heading = HEADING.matchEntire(line)
            if (heading != null) {
                closeCurrentSection()
                val level = heading.groupValues[1].length // 2 pour ##, 3 pour ###
                val depth = level - 2                     // place du titre dans la pile
                // Couper la pile : on ne garde que les titres de niveau supérieur
                if (headings.size > depth) {
                    headings.subList(depth, headings.size).clear()
                }
                headings.add(heading.groupValues[2].trim())
            } else {
                currentLines.add(line)
            }
        }
        closeCurrentSection()

        return sections
    }

    private companion object {
        val DOCUMENT_TITLE = Regex("^# .+$")
        // Titres de niveau 2 à 6
        val HEADING = Regex("^(#{2,6}) (.+)$")
    }
}
