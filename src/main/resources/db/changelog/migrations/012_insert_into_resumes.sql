--liquibase formatted sql
--changeset Aktan Dzhumabekov:12

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
        'Backend Developer',
        select ID from CATEGORIES where NAME = 'Java Backend Developer',
        80000),

        (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
         'Junior Data Engineer',
         select ID from CATEGORIES where NAME = 'Data Engineer',
         45000),

        (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
        'Учитель информатики',
         select ID from CATEGORIES where NAME = 'Преподаватель',
         23000);

insert into RESUMES(applicant_id, name, category_id, salary)
values(select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
       'Unity Game Designer',
       select ID from CATEGORIES where NAME = 'Game Designer',
       120000),
        (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
         'Дизайнер 3D объектов в 3DS MAX',
         select ID from CATEGORIES where NAME = '3D Designer',
         67000);

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
        'Junior Python Backend Developer',
        select ID from CATEGORIES where NAME = 'Программист',
        70000);

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
        'React.js Frontend Developer',
        select ID from CATEGORIES where NAME = 'Программист',
        40000),
        (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant'),
         'Учитель математики',
         select ID from CATEGORIES where NAME = 'Преподаватель',
         30000);