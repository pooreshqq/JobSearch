--liquibase formatted sql
--changeset Aktan Dzhumabekov:22

insert into USER_TYPES(TYPE)
values ('Applicant'),
       ('Employer');