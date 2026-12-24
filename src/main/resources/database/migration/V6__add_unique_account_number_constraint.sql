
ALTER TABLE customer_account ADD CONSTRAINT uq_customer_account_number UNIQUE (account_number);

ALTER TABLE customer_account ADD CONSTRAINT uq_customer_account_name UNIQUE (account_name);