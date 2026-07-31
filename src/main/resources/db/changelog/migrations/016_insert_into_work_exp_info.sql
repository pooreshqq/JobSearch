--liquibase formatted sql
--changeset Aktan Dzhumabekov:16

insert into WORK_EXPERIENCE_INFO(RESUME_ID, "YEAR", COMPANY_NAME, POSITION, RESPONSIBILITIES)
values (
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        2024,
        'Pony Express',
        'Экспедитор',
        'Доставка/отправка документов'
       );

insert into WORK_EXPERIENCE_INFO(RESUME_ID, "YEAR", COMPANY_NAME, POSITION, RESPONSIBILITIES)
values (
        select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
        2024,
        'Geeks',
        'Ментор по фронтэнду',
        'Помощь ученикам'
       );