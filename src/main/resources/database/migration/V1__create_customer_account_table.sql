create table customer_account (
    account_balance numeric(38,2) not null,
    active bit,
    id uniqueidentifier not null,
    account_name varchar(255) not null,
    account_number varchar(255) not null,
    primary key (id)
);
