create table customer_transaction (
    origin_account_number varchar(255) not null,
    destination_account_number varchar(255) not null,
    amount_to_send numeric(38,2) not null,
    constraint chk_customer_transaction_amount check (amount_to_send > 0)
);