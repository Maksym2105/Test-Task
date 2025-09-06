-- Create user_accounts table
CREATE TABLE user_accounts (
    account_id VARCHAR(50) PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    given_name VARCHAR(100) NOT NULL,
    family_name VARCHAR(100) NOT NULL,
    email VARCHAR(255),
    status ENUM('active', 'inactive', 'suspended') DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO user_accounts (account_id, username, given_name, family_name, email, status) VALUES
('mysql-user-1', 'grace.hopper', 'Grace', 'Hopper', 'grace.hopper@company.com', 'active'),
('mysql-user-2', 'alan.turing', 'Alan', 'Turing', 'alan.turing@company.com', 'active'),
('mysql-user-3', 'ada.lovelace', 'Ada', 'Lovelace', 'ada.lovelace@company.com', 'active'),
('mysql-user-4', 'claude.shannon', 'Claude', 'Shannon', 'claude.shannon@company.com', 'active'),
('mysql-user-5', 'john.vonneumann', 'John', 'Von Neumann', 'john.vonneumann@company.com', 'active');

-- Indexes
CREATE INDEX idx_user_accounts_username ON user_accounts(username);
CREATE INDEX idx_user_accounts_name ON user_accounts(given_name, family_name);
CREATE INDEX idx_user_accounts_status ON user_accounts(status);
