--liquibase formatted sql
--changeset Aktan Dzhumabekov:20

insert into MESSAGES(RESPONDED_APPLICANTS_ID, CONTENT)
values (
        select ID from RESPONDED_APPLICANTS where RESUME_ID = (select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant')) and VACANCY_ID = (select ID from VACANCIES where NAME = 'Junior Java Backend Developer' and AUTHOR_ID = (select ID from USERS where NAME = 'Dastan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'employer')),
        'Поздравляем! Вы приняты'
       ),
       (
        select ID from RESPONDED_APPLICANTS where RESUME_ID = (select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant')) and VACANCY_ID = (select ID from VACANCIES where NAME = 'Учитель информатики в школу' and AUTHOR_ID = (select ID from USERS where EMAIL = 'tmp@example.com' and ACCOUNT_TYPE = 'employer')),
        'Поздравляем! Вы нам подходите. Вам подойдут 5 и 8 классы? Ваша недельная нагрузка будет составлять 20 часов в неделю'
       ),
       (
        select ID from RESPONDED_APPLICANTS where RESUME_ID = (select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where EMAIL = 'test2@example.com' and ACCOUNT_TYPE = 'applicant')) and VACANCY_ID = (select ID from VACANCIES where NAME = 'Junior Java Backend Developer' and AUTHOR_ID = (select ID from USERS where EMAIL = 'tmp1@example.com' and ACCOUNT_TYPE = 'employer')),
        'Сожалеем, вы нам не подходите'
       );
