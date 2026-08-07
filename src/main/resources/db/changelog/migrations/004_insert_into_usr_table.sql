--liquibase formatted sql
--changeset Aktan Dzhumabekov:4


insert into USERS(name, surname, age, email, password, phone_number, avatar, user_type_id)
values ('Aktan', 'Dzhumabekov', 20, 'test1@example.com', '123qwerty', '+996001000000', null, (select ID from USER_TYPES where TYPE = 'Applicant')),
       ('Ilyas', 'Dzhaparov', 20, 'test2@example.com', '123qwerty', '+996001000001', null, (select ID from USER_TYPES where TYPE = 'Applicant')),
       ('Bagart', 'Nurmukanbetov', 20, 'test3@example.com', '123qwerty', '+996001000002', null, (select ID from USER_TYPES where TYPE = 'Applicant')),
       ('Rahim', 'Zamirbek uulu', 20, 'test4@example.com', '123qwerty', '+996001000003', null, (select ID from USER_TYPES where TYPE = 'Applicant'));

insert into USERS(name, surname, age, email, password, phone_number, avatar, user_type_id)
values ('Dastan', 'Dzhumabekov', 20, 'tmp1@example.com', '123qwerty', '+996002000000', null, (select ID from USER_TYPES where TYPE = 'Employer')),
       ('Salman', 'Saparaliev', 20, 'tmp@example.com', '123qwerty', '+996002000001', null, (select ID from USER_TYPES where TYPE = 'Employer'));