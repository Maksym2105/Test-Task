-- Create enterprise_users table
CREATE TABLE enterprise_users (
    employee_id VARCHAR2(50) PRIMARY KEY,
    user_login VARCHAR2(100) NOT NULL UNIQUE,
    first_name VARCHAR2(100) NOT NULL,
    last_name VARCHAR2(100) NOT NULL,
    email VARCHAR2(255),
    hire_date DATE DEFAULT SYSDATE,
    salary NUMBER(10,2),
    department VARCHAR2(100)
);

-- Insert sample data
INSERT INTO enterprise_users (employee_id, user_login, first_name, last_name, email, hire_date, salary, department) VALUES
('oracle-user-1', 'steve.jobs', 'Steve', 'Jobs', 'steve.jobs@company.com', DATE '2020-01-15', 150000, 'Executive');
INSERT INTO enterprise_users (employee_id, user_login, first_name, last_name, email, hire_date, salary, department) VALUES
('oracle-user-2', 'bill.gates', 'Bill', 'Gates', 'bill.gates@company.com', DATE '2019-03-20', 140000, 'Executive');
INSERT INTO enterprise_users (employee_id, user_login, first_name, last_name, email, hire_date, salary, department) VALUES
('oracle-user-3', 'elon.musk', 'Elon', 'Musk', 'elon.musk@company.com', DATE '2021-06-10', 160000, 'Engineering');
INSERT INTO enterprise_users (employee_id, user_login, first_name, last_name, email, hire_date, salary, department) VALUES
('oracle-user-4', 'sundar.pichai', 'Sundar', 'Pichai', 'sundar.pichai@company.com', DATE '2018-11-05', 135000, 'Technology');
INSERT INTO enterprise_users (employee_id, user_login, first_name, last_name, email, hire_date, salary, department) VALUES
('oracle-user-5', 'satya.nadella', 'Satya', 'Nadella', 'satya.nadella@company.com', DATE '2020-09-12', 145000, 'Technology');

-- Indexes
CREATE INDEX idx_enterprise_users_login ON enterprise_users(user_login);
CREATE INDEX idx_enterprise_users_name ON enterprise_users(first_name, last_name);
CREATE INDEX idx_enterprise_users_department ON enterprise_users(department);

COMMIT;
