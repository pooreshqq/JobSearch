--liquibase formatted sql
--changeset Aktan Dzhumabekov:2


insert into USERS(name, surname, age, email, password, phone_number, avatar, account_type)
values ('Aktan', 'Dzhumabekov', 20, 'test1@example.com', '123qwerty', '+996001000000', null, 'applicant'),
       ('Ilyas', 'Dzhaparov', 20, 'test2@example.com', '123qwerty', '+996001000001', null, 'applicant'),
       ('Bagart', 'Nurmukanbetov', 20, 'test3@example.com', '123qwerty', '+996001000002', null, 'applicant'),
       ('Rahim', 'Zamirbek uulu', 20, 'test4@example.com', '123qwerty', '+996001000003', null, 'applicant');

insert into USERS(name, surname, age, email, password, phone_number, avatar, account_type)
values ('Dastan', 'Dzhumabekov', 20, 'tmp1@example.com', '123qwerty', '+996002000000', null, 'employer'),
       ('Salman', 'Saparaliev', 20, 'tmp@example.com', '123qwerty', '+996002000001', null, 'employer');