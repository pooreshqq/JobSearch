--liquibase formatted sql
--changeset Aktan Dzhumabekov:10

insert into CONTACT_TYPES(type)
values ('Telegram'),
       ('WhatsApp'),
       ('Email'),
       ('Phone number'),
       ('WeChat');