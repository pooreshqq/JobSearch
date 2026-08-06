--liquibase formatted sql
--changeset Aktan Dzhumabekov:8

insert into VACANCIES(name, description, category_id, salary, exp_from, exp_to, is_active, author_id, created_date, UPDATE_TIME)
values ('Junior Java Backend Developer',
        'Нуждаемся в бэкенд программисте, опыт не требуется',
        select ID from CATEGORIES where name = 'Java Backend Developer',
        120000,
        0,
        1,
        true,
        select ID from USERS where name = 'Dastan' and surname = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer'),
        '2026-07-28',
        null),

        ('Middle Frontend Designer',
         'Нужен дизайнер сайтов в нашу контору',
         select ID from CATEGORIES where name = 'Frontend Designer',
         67000,
         1,
         2,
         true,
         select ID from USERS where name = 'Dastan' and surname = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer'),
         '2026-07-29',
         null);

insert into VACANCIES(name, description, category_id, salary, exp_from, exp_to, is_active, author_id, created_date)
values ('Учитель информатики в школу',
        'В 70 школу нужен учитель информатики на полную ставку',
        select ID from CATEGORIES where NAME = 'Преподаватель',
        30000,
        0,
        15,
        true,
        select ID from USERS where NAME = 'Salman' and SURNAME = 'Saparaliev' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer'),
        '2026-01-16'),

        ('Senior Data Engineer',
         'Нужен дата инженер в гос. компанию',
         select ID from CATEGORIES where name = 'Программист',
         45000,
         5,
         7,
         true,
         select ID from USERS where NAME = 'Salman' and SURNAME = 'Saparaliev' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer'),
         '2026-07-26');
