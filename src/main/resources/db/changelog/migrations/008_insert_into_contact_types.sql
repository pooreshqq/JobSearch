--liquibase formatted sql
--changeset Aktan Dzhumabekov:8

insert into CONTACT_TYPES(type)
values ('Telegram'),
       ('WhatsApp'),
       ('Email'),
       ('Phone number'),
       ('WeChat');