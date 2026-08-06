--liquibase formatted sql
--changeset Aktan Dzhumabekov:16

insert into EDUCATION_INFO(resume_id, institution, program, start_date, end_date, degree)
values (
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КГТУ им. Раззакова',
        'Программная инженерия',
        '2024-09-01',
        '2028-05-25',
        'Бакалавр'
       ),
       (
        select ID from RESUMES where NAME = 'Junior Data Engineer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'Attractor School',
        'Java Spring',
        '2026-01-16',
        '2026-12-16',
        'Бакалавр'
       ),
       (
        select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КНУ им. Ж. Баласагына',
        'Преподаватель информатики',
        '2025-09-01',
        '2029-05-25',
        'Бакалавр'
       );

insert into EDUCATION_INFO(RESUME_ID, INSTITUTION, PROGRAM, START_DATE, END_DATE, DEGREE)
values (
        select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КГТУ им. И. Раззакова',
        'Программная инженерия',
        '2024-09-01',
        '2028-05-25',
        'Бакалавр'
       ),
       (
        select ID from RESUMES where NAME = 'Дизайнер 3D объектов в 3DS MAX' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КГТУ им. И. Раззакова',
        'Программная инженерия',
        '2024-09-01',
        '2028-05-25',
        'Бакалавр'
       );

insert into EDUCATION_INFO(RESUME_ID, INSTITUTION, PROGRAM, START_DATE, END_DATE, DEGREE)
values (
        select ID from RESUMES where NAME = 'Junior Python Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КГТУ им. И. Раззакова',
        'Программная инженерия',
        '2024-09-01',
        '2028-05-25',
        'Бакалавр'
       );

insert into EDUCATION_INFO(RESUME_ID, INSTITUTION, PROGRAM, START_DATE, END_DATE, DEGREE)
values (
        select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КГТУ им. И. Раззакова',
        'Программная инженерия',
        '2024-09-01',
        '2028-05-25',
        'Бакалавр'
       ),
       (
        select ID from RESUMES where NAME = 'Учитель математики' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        'КНУ им. Ж. Баласагына',
        'Преподаватель математики',
        '2025-09-01',
        '2029-05-25',
        'Бакалавр'
        );