create table if not exists categories (
    id int auto_increment primary key,
    name varchar(255) not null,
    parent_id int,

    foreign key (parent_id) references categories(id)
);

create table if not exists users (
    id int auto_increment primary key,
    name varchar(100),
    surname varchar(100),
    age int,
    email varchar(255) unique not null,
    password varchar(255) not null,
    phone_number varchar(55),
    avatar varchar(500),
    account_type varchar(50)
);

create table if not exists vacancies (
    id int auto_increment primary key,
    name varchar(255) not null,
    description varchar,
    category_id int,
    salary real,
    exp_from int,
    exp_to int,
    is_active boolean default true,
    author_id int,
    created_date timestamp default now(),
    update_time timestamp default now(),

    foreign key (category_id) references categories(id),
    foreign key (author_id) references users(id)
);

create table if not exists contact_types (
    id int auto_increment primary key,
    type varchar(100) not null unique
);

create table if not exists resumes (
    id int auto_increment primary key,
    applicant_id int not null,
    name varchar(255) not null,
    category_id int,
    salary real,
    is_active boolean default true,
    created_date timestamp default now(),
    update_time timestamp default now(),

    foreign key (applicant_id) references users(id),
    foreign key (category_id) references categories(id)
);

create table if not exists contacts_info (
    id int auto_increment primary key,
    type_id int not null,
    resume_id int not null,
    info varchar(255) not null,

    foreign key (type_id) references contact_types(id),
    foreign key (resume_id) references resumes(id)
);

create table if not exists education_info (
    id int auto_increment primary key,
    resume_id int not null,
    institution varchar(255) not null,
    program varchar(255),
    start_date date,
    end_date date,
    degree varchar(100),

    foreign key (resume_id) references resumes(id)
);

create table if not exists work_experience_info (
    id int auto_increment primary key,
    resume_id int not null,
    years int,
    company_name varchar(255) not null,
    position varchar(255) not null,
    responsibilities varchar,

    foreign key (resume_id) references resumes(id)
);

create table if not exists responded_applicants (
    id int auto_increment primary key,
    resume_id int not null,
    vacancy_id int not null,
    confirmation boolean default false,

    foreign key (resume_id) references resumes(id),
    foreign key (vacancy_id) references vacancies(id)
);

create table if not exists messages (
    id int auto_increment primary key,
    responded_applicants int not null,
    content varchar not null,
    timestamp timestamp default now(),

    foreign key (responded_applicants) references responded_applicants(id)
);

insert into categories(name)
values ('Программист'),
       ('Дизайнер');

insert into users(name, surname, age, email, password, phone_number, avatar, account_type) values
('Aktan', 'Dzhumabekov', 20, 'aktandzmbkv@mail.ru', '123qwerty', '+996555996447', null, 'applicant'),
('Dastan', 'Dzhumabekov', 20, 'dstnzmbkv@gmail.com', '123password', '+996709066967', null, 'employer');

insert into resumes(applicant_id, name, category_id, salary)
values (select ID from USERS where name = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant', 'Senior Java Backend Developer', select ID from CATEGORIES where NAME = 'Программист', 50000),
       (select ID from USERS where name = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant', 'Junior Frontend Designer', select ID from CATEGORIES where NAME = 'Дизайнер', 120000);

insert into vacancies(name, description, category_id, salary, exp_from, exp_to, author_id)
values ('Бэкенд программист', 'Java, Spring, PostgreSQL', select ID from CATEGORIES where NAME = 'Программист', 55000, 1, 3, select ID from USERS where NAME = 'Dastan' and ACCOUNT_TYPE = 'employer'),
       ('Дизайнер сайтов', 'HTML, CSS, JavaScript, React.js', select ID from CATEGORIES where NAME = 'Дизайнер', 120000, 3, 5, select ID from USERS where NAME = 'Dastan' and ACCOUNT_TYPE = 'employer');

insert into responded_applicants(resume_id, vacancy_id, confirmation)
values(select ID from RESUMES where APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant') and NAME = 'Senior Java Backend Developer', select ID from VACANCIES where NAME = 'Бэкенд программист' and author_id = (select ID from USERS where NAME = 'Dastan' and ACCOUNT_TYPE = 'employer'), true),
      (select ID from RESUMES where APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant') and NAME = 'Junior Frontend Designer', select ID from VACANCIES where NAME = 'Дизайнер сайтов' and author_id = (select ID from USERS where NAME = 'Dastan' and ACCOUNT_TYPE = 'employer'), false);

insert into education_info(resume_id, institution, program, start_date, end_date, degree)
values(select ID from RESUMES where name = 'Senior Java Backend Developer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), 'KSTU', 'Computer Science', '2024-09-01', '2028-05-25', 'major'),
      (select ID from RESUMES where name = 'Junior Frontend Designer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), 'KSTU', 'Компьютерная графика и дизайн', '2024-09-01', '2024-05-25', 'minor');

insert into work_experience_info(resume_id, years, company_name, position, responsibilities)
values (select ID from RESUMES where name = 'Senior Java Backend Developer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), 1, 'Pony Express', 'Data Engineer', 'Ein Cola trinken' ),
       (select ID from RESUMES where name = 'Junior Frontend Designer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), 2, 'УВК ШГ70', 'Informatics teacher', 'Обслуживание учебных ПК, таскать тяжести, сидеть на работе и протирать штаны');

insert into messages(responded_applicants, content)
values (select ID from RESPONDED_APPLICANTS where RESUME_ID = (select ID from RESUMES where APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant') and NAME = 'Senior Java Backend Developer') and VACANCY_ID = (select ID from VACANCIES where NAME = 'Бэкенд программист' and author_id = (select ID from USERS where NAME = 'Dastan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'employer')), 'Вы нам подходите'),
       (select ID from RESPONDED_APPLICANTS where RESUME_ID = (select ID from RESUMES where APPLICANT_ID = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant') and NAME = 'Junior Frontend Designer') and VACANCY_ID = (select ID from VACANCIES where NAME = 'Дизайнер сайтов' and author_id = (select ID from USERS where NAME = 'Dastan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'employer')), 'Вы нам не подходите');

insert into contact_types(type)
values ('email'),
       ('phone'),
       ('Whatsapp'),
       ('Telegram');

insert into contacts_info(type_id, resume_id, info)
values (select ID from CONTACT_TYPES where TYPE = 'email', select ID from RESUMES where NAME = 'Junior Frontend Designer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), 'test@example.com'),
       (select ID from CONTACT_TYPES where TYPE = 'Telegram', select ID from RESUMES where NAME = 'Junior Frontend Designer' and applicant_id = (select ID from USERS where NAME = 'Aktan' and SURNAME = 'Dzhumabekov' and ACCOUNT_TYPE = 'applicant'), '@testtelegram');