CREATE TABLE IF NOT EXISTS job_application (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(255) NOT NULL,
    position VARCHAR(255) NOT NULL,
    salary DOUBLE NOT NULL,
    status VARCHAR(50) NOT NULL
);