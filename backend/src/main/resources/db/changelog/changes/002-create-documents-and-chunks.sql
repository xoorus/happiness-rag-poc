--liquibase formatted sql

--changeset bastien:002-create-documents
CREATE TABLE documents (
    id    TEXT PRIMARY KEY,   -- nom du fichier sans extension, ex. "cgv"
    title TEXT NOT NULL       -- ligne "# ..." du document
);
--rollback DROP TABLE documents;

--changeset bastien:002-create-chunks
CREATE TABLE chunks (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    document_id TEXT        NOT NULL REFERENCES documents (id) ON DELETE CASCADE,
    position    INT         NOT NULL,  -- ordre du passage dans le document (0, 1, 2...)
    headings    TEXT[]      NOT NULL,  -- fil d'Ariane, vide pour l'introduction
    content     TEXT        NOT NULL,
    embedding   VECTOR(768) NOT NULL,  -- dimension imposée par le modèle d'embedding
    CONSTRAINT chunks_document_position_uk UNIQUE (document_id, position)
);
--rollback DROP TABLE chunks;
