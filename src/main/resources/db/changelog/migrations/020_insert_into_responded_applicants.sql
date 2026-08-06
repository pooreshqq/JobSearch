--liquibase formatted sql
--changeset Aktan Dzhumabekov:20

insert into RESPONDED_APPLICANTS(resume_id, vacancy_id, confirmation)
values (
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        select ID from VACANCIES where NAME = 'Junior Java Backend Developer' and AUTHOR_ID = (select ID from USERS where NAME = 'Dastan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer')),
        true
       ),
       (
        select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        select ID from VACANCIES where NAME = 'Учитель информатики в школу' and AUTHOR_ID = (select ID from USERS where EMAIL = 'tmp@example.com' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer')),
        true
       ),
       (
        select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where EMAIL = 'test2@example.com' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        select ID from VACANCIES where NAME = 'Junior Java Backend Developer' and AUTHOR_ID = (select ID from USERS where EMAIL = 'tmp1@example.com' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Employer')),
        false
       );