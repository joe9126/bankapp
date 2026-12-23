ALTER TABLE customer_transaction
ADD id uniqueidentifier NOT NULL
    CONSTRAINT DF_customer_transaction_id DEFAULT NEWID();

ALTER TABLE customer_transaction
ADD CONSTRAINT PK_customer_transaction PRIMARY KEY (id);
