-- Create users table
CREATE TABLE users (
    user_id VARCHAR(50) PRIMARY KEY,
    login VARCHAR(100) NOT NULL UNIQUE,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO users (user_id, login, first_name, last_name) VALUES
('example-user-id-1', 'user-1', 'User', 'Userenko'),
('example-user-id-2', 'user-2', 'Testuser', 'Testov'),
('example-user-id-3', 'john.doe', 'John', 'Doe'),
('example-user-id-4', 'jane.smith', 'Jane', 'Smith'),
('example-user-id-5', 'bob.wilson', 'Bob', 'Wilson');

-- Indexes
CREATE INDEX idx_users_login ON users(login);
CREATE INDEX idx_users_name ON users(first_name, last_name);
