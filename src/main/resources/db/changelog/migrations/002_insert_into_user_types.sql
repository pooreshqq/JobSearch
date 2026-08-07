--liquibase formatted sql
--changeset Aktan Dzhumabekov:2

insert into USER_TYPES(TYPE)
values ('Applicant'),
       ('Employer');