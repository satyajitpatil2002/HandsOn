CREATE TABLE IF NOT EXISTS accounts (
    account_no   VARCHAR(20)     PRIMARY KEY,
    owner_name   VARCHAR(100)    NOT NULL,
    balance      NUMERIC(15,2)   NOT NULL DEFAULT 0.00,
    email        VARCHAR(100),
    created_at   TIMESTAMP       DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO accounts (account_no, owner_name, balance, email) VALUES
    ('ACC001', 'Satyajit', 50000.00, 'satyajit@gmail.com'),
    ('ACC002', 'Kaka',     30000.00, 'kaka@gmail.com'),
    ('ACC003', 'Ravi',     20000.00, 'ravi@gmail.com');