
    create table users (
        id uniqueidentifier not null,
        first_name varchar(255),
        last_name varchar(255),
        password varchar(255),
        role varchar(255) check ((role in ('USER','ADMIN'))),
        username varchar(255),
        primary key (id)
    );
