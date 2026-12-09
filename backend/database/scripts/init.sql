CREATE TYPE manelog_role AS ENUM ('OWNER','ADMIN','MEMBER');

CREATE TABLE manelog_user
(
    id                  SERIAL PRIMARY KEY,
    email               VARCHAR(255) UNIQUE NOT NULL,
    secret              VARCHAR(255)        NOT NULL,
    manelog_role        MANELOG_ROLE        NOT NULL,
    force_secret_change BOOLEAN             NOT NULL
)
