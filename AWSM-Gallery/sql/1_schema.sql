DROP TABLE IF EXISTS "users";
DROP TABLE IF EXISTS "tags";
DROP TABLE IF EXISTS "pictures";
DROP TABLE IF EXISTS "tagging";
DROP TYPE IF EXISTS "role";

CREATE TYPE role AS ENUM ('admin', 'user');

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username varchar(255) NOT NULL UNIQUE CHECK(char_length(username) >= 5),
    email varchar(255) NOT NULL UNIQUE CHECK(email LIKE '_%@_%._%'),
    fullname varchar(255) NOT NULL CHECK(char_length(fullname) > 0),
    password_hash varchar(255) NOT NULL,
    role role NOT NULL
);

CREATE TABLE tags (
    tag_id SERIAL PRIMARY KEY,
    name varchar(255) NOT NULL CHECK(char_length(name) > 0)
);

CREATE TABLE pictures (
    picture_id SERIAL PRIMARY KEY,
    owner_id INT REFERENCES users(user_id) NOT NULL,
    description TEXT NOT NULL
);

CREATE TABLE tagging (
  tag_id INT REFERENCES tags(tag_id) NOT NULL,
  picture_id INT REFERENCES pictures(picture_id) NOT NULL,
  UNIQUE(tag_id, picture_id)
);