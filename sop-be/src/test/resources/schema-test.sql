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

DROP TABLE IF EXISTS bp;

-- noinspection SqlResolve @ routine/"uuidv7"
CREATE TABLE bp
(
  id          uuid PRIMARY KEY     DEFAULT uuidv7(),
  sbp         smallint    NOT NULL CHECK (sbp BETWEEN 1 AND 299),
  dbp         smallint    NOT NULL CHECK (dbp BETWEEN 1 AND 299),
  hr          smallint    NOT NULL CHECK (hr BETWEEN 40 AND 180),
  measured_at timestamptz NOT NULL DEFAULT now(),
  CONSTRAINT bp_dbp_lt_sbp CHECK (dbp < sbp)
);

CREATE INDEX IF NOT EXISTS idx_bp_measured_at ON bp (measured_at);
