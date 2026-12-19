package com.demo.rag.happiness.generation

class EmptyIndexException :
    RuntimeException("Aucun passage trouvé : les documents sont-ils indexés ? (POST /api/reindex)")
