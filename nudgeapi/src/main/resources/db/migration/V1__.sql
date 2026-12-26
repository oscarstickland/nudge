CREATE SEQUENCE IF NOT EXISTS app_user_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE app_user
(
    id          BIGINT                      NOT NULL,
    google_sub  VARCHAR(255)                NOT NULL,
    email       VARCHAR(255)                NOT NULL,
    name        VARCHAR(255)                NOT NULL,
    picture_url VARCHAR(255),
    created_at  TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    last_login  TIMESTAMP(6) WITH TIME ZONE,
    CONSTRAINT pk_app_user PRIMARY KEY (id)
);

ALTER TABLE app_user
    ADD CONSTRAINT uc_app_user_google_sub UNIQUE (google_sub);