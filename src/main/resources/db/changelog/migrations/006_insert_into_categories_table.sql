--liquibase formatted sql
--changeset Aktan Dzhumabekov:6

insert into CATEGORIES(name)
values ('Программист'),
       ('Дизайнер'),
       ('Преподаватель');

insert into CATEGORIES(name, PARENT_ID)
values ('Java Backend Developer', select ID from CATEGORIES where name = 'Программист'),
       ('Data Engineer', select ID from CATEGORIES where name = 'Программист'),
       ('Frontend Designer', select ID from CATEGORIES where name = 'Дизайнер'),
       ('3D Designer', select ID from CATEGORIES where name = 'Дизайнер'),
       ('Game Designer', select ID from CATEGORIES where name = 'Дизайнер'),
       ('Репетитор по ОРТ', select ID from CATEGORIES where name = 'Преподаватель');
