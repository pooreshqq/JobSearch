--liquibase formatted sql
--changeset Aktan Dzhumabekov:18
insert into WORK_EXPERIENCE_INFO(RESUME_ID, YEARS, COMPANY_NAME, POSITION, RESPONSIBILITIES)
values (
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        2024,
        'Pony Express',
        'Экспедитор',
        'Доставка/отправка документов'
       );

insert into WORK_EXPERIENCE_INFO(RESUME_ID, YEARS, COMPANY_NAME, POSITION, RESPONSIBILITIES)
values (
        select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and USER_TYPE_ID = (select ID from USER_TYPES where TYPE = 'Applicant')),
        2024,
        'Geeks',
        'Ментор по фронтэнду',
        'Помощь ученикам'
       );