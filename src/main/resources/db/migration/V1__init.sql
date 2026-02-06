CREATE TABLE artist (
                        id UUID PRIMARY KEY,
                        nome VARCHAR(200) NOT NULL,
                        tipo VARCHAR(20) NOT NULL
);

CREATE TABLE album (
                       id UUID PRIMARY KEY,
                       titulo VARCHAR(200) NOT NULL
);

CREATE TABLE artist_album (
                              artist_id UUID NOT NULL REFERENCES artist(id),
                              album_id UUID NOT NULL REFERENCES album(id),
                              PRIMARY KEY (artist_id, album_id)
);

CREATE TABLE album_image (
                             id UUID PRIMARY KEY,
                             album_id UUID NOT NULL REFERENCES album(id),
                             object_key VARCHAR(400) NOT NULL
);

CREATE TABLE regional (
                          id UUID PRIMARY KEY,
                          nome VARCHAR(120) NOT NULL,
                          ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE refresh_token (
                               id UUID PRIMARY KEY,
                               user_name VARCHAR(120) NOT NULL,
                               token VARCHAR(500) NOT NULL,
                               expires_at TIMESTAMP NOT NULL
);