-- Create user_table for LDAP-like data
CREATE TABLE user_table (
    ldap_login VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    email VARCHAR(255),
    department VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO user_table (ldap_login, name, surname, email, department) VALUES
('ldap-user-1', 'Alice', 'Johnson', 'alice.johnson@company.com', 'Engineering'),
('ldap-user-2', 'Charlie', 'Brown', 'charlie.brown@company.com', 'Marketing'),
('ldap-user-3', 'Diana', 'Prince', 'diana.prince@company.com', 'Sales'),
('ldap-user-4', 'Edward', 'Norton', 'edward.norton@company.com', 'HR'),
('ldap-user-5', 'Fiona', 'Apple', 'fiona.apple@company.com', 'Finance');

-- Indexes
CREATE INDEX idx_user_table_name ON user_table(name, surname);
CREATE INDEX idx_user_table_department ON user_table(department);
