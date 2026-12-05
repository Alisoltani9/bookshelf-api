CREATE TABLE books (
 id BIGSERIAL PRIMARY KEY,
 title varchar(255) NOT NULL,
 author varchar(255) NOT NULL,
 isbn varchar(255) UNIQUE,
 published_year int,
 available boolean NOT NULL DEFAULT TRUE
);