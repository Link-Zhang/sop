DROP TABLE IF EXISTS todo;

-- noinspection SqlResolve @ routine/"uuidv7"
CREATE TABLE todo
(
  id         uuid PRIMARY KEY      DEFAULT uuidv7(),
  content    varchar(255) NOT NULL,
  done       boolean      NOT NULL DEFAULT false,
  created_at timestamptz  NOT NULL DEFAULT now(),
  CONSTRAINT todo_content_not_blank CHECK (length(btrim(content)) > 0)
);

CREATE INDEX IF NOT EXISTS idx_todo_created_at ON todo (created_at);
