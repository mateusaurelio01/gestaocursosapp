CREATE TABLE users(
id UUID PRIMARY KEY ,
name VARCHAR(100),
email VARCHAR(100),
password VARCHAR(100)
);

ALTER TABLE tb_users DROP COLUMN role_enum;
