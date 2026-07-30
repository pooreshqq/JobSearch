--liquibase formatted sql
--changeset Aktan Dzhumabekov:10

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant',
        'Backend Developer',
        select ID from CATEGORIES where NAME = 'Java Backend Developer',
        80000),

        (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant',
         'Junior Data Engineer',
         select ID from CATEGORIES where NAME = 'Data Engineer',
         45000),

        (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant',
        'Учитель информатики',
         select ID from CATEGORIES where NAME = 'Преподаватель',
         23000);

insert into RESUMES(applicant_id, name, category_id, salary)
values(select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant',
       'Unity Game Designer',
       select ID from CATEGORIES where NAME = 'Game Designer',
       120000),
        (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant',
         'Дизайнер 3D объектов в 3DS MAX',
         select ID from CATEGORIES where NAME = '3D Designer',
         67000);

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant',
        'Junior Python Backend Developer',
        select ID from CATEGORIES where NAME = 'Программист',
        70000);

insert into RESUMES(applicant_id, name, category_id, salary)
values (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant',
        'React.js Frontend Developer',
        select ID from CATEGORIES where NAME = 'Программист',
        40000),
        (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant',
         'Учитель математики',
         select ID from CATEGORIES where NAME = 'Преподаватель',
         30000);