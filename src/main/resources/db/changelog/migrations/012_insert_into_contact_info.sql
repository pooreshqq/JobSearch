--liquibase formatted sql
--changeset Aktan Dzhumabekov:12

insert into CONTACT_INFO(type_id, resume_id, info)
values (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram1'),
       (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Junior Data Engineer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram1'),
       (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram1'),


       (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
         select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
         select PHONE_NUMBER from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
       (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
        select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        select PHONE_NUMBER from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
       (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
        select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        select PHONE_NUMBER from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),


       (select ID from CONTACT_TYPES where TYPE = 'Email',
         select ID from RESUMES where NAME = 'Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
         select EMAIL from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant' ),
       (select ID from CONTACT_TYPES where TYPE = 'Email',
        select ID from RESUMES where NAME = 'Junior Data Engineer' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        select EMAIL from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant' ),
       (select ID from CONTACT_TYPES where TYPE = 'Email',
        select ID from RESUMES where NAME = 'Учитель информатики' and APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'),
        select EMAIL from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant' );

insert into CONTACT_INFO(type_id, resume_id, info)
values (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram2'),
       (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Дизайнер 3D объектов в 3DS MAX' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram2'),


        (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
         select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
         select PHONE_NUMBER from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
        (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
         select ID from RESUMES where NAME = 'Дизайнер 3D объектов в 3DS MAX' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
         select PHONE_NUMBER from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),


       (select ID from CONTACT_TYPES where TYPE = 'Email',
        select ID from RESUMES where NAME = 'Unity Game Designer' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
        select EMAIL from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
       (select ID from CONTACT_TYPES where TYPE = 'Email',
        select ID from RESUMES where NAME = 'Дизайнер 3D объектов в 3DS MAX' and APPLICANT_ID = (select ID from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant'),
        select EMAIL from USERS where NAME = 'Ilyas' and SURNAME = 'Dzhaparov' and ACCOUNT_TYPE = 'applicant');

insert into CONTACT_INFO(type_id, resume_id, info)
values(select ID from CONTACT_TYPES where TYPE = 'Telegram',
       select ID from RESUMES where NAME = 'Junior Python Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant'),
       '@test_telegram3'),
       (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
        select ID from RESUMES where NAME = 'Junior Python Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant'),
        select PHONE_NUMBER from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant'),
       (select ID from CONTACT_TYPES where TYPE = 'Email',
        select ID from RESUMES where NAME = 'Junior Python Backend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant'),
        select EMAIL from USERS where NAME = 'Bagart' and SURNAME = 'Nurmukanbetov' and ACCOUNT_TYPE = 'applicant');

insert into CONTACT_INFO(type_id, resume_id, info)
values (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram4'),
       (select ID from CONTACT_TYPES where TYPE = 'Telegram',
        select ID from RESUMES where NAME = 'Учитель математики' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
        '@test_telegram4'),

        (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
         select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
         select PHONE_NUMBER from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
        (select ID from CONTACT_TYPES where TYPE = 'WhatsApp',
         select ID from RESUMES where NAME = 'Учитель математики' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
         select PHONE_NUMBER from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),

        (select ID from CONTACT_TYPES where TYPE = 'Email',
         select ID from RESUMES where NAME = 'React.js Frontend Developer' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
         select EMAIL from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
        (select ID from CONTACT_TYPES where TYPE = 'Email',
         select ID from RESUMES where NAME = 'Учитель математики' and APPLICANT_ID = (select ID from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant'),
         select EMAIL from USERS where NAME = 'Rahim' and SURNAME = 'Zamirbek uulu' and ACCOUNT_TYPE = 'applicant');

