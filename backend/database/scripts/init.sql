CREATE TABLE manelog_user
(
    id             SERIAL PRIMARY KEY,
    email          VARCHAR(255) UNIQUE NOT NULL,
    secret       VARCHAR(255)        NOT NULL
)
