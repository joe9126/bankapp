INSERT INTO customer_account (id, account_name, account_number, account_balance, active)
VALUES
    (NEWID(), 'Test Account One', '1000000001', 5000.00, 1),
    (NEWID(), 'Test Account Two', '1000000002', 2500.00, 1);