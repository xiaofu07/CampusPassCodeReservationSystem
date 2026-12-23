CREATE DATABASE IF NOT EXISTS campus_access_sys
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE campus_access_sys;

CREATE TABLE IF NOT EXISTS `user` (
    user_id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    id_card VARCHAR(32) NOT NULL,
    phone VARCHAR(32) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user',
    PRIMARY KEY (user_id),
    UNIQUE KEY uq_user_username (username)
);

CREATE TABLE IF NOT EXISTS admin (
    admin_id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    PRIMARY KEY (admin_id),
    UNIQUE KEY uq_admin_username (username)
);

CREATE TABLE IF NOT EXISTS department (
    department_id INT NOT NULL AUTO_INCREMENT,
    department_name VARCHAR(100) NOT NULL,
    department_type VARCHAR(100) NOT NULL,
    PRIMARY KEY (department_id)
);

CREATE TABLE IF NOT EXISTS appointment (
    appointment_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    campus VARCHAR(100) NOT NULL,
    appointment_time VARCHAR(32) NOT NULL,
    reason VARCHAR(500),
    status VARCHAR(20) NOT NULL DEFAULT 'pending',
    PRIMARY KEY (appointment_id),
    KEY idx_appointment_user_id (user_id),
    CONSTRAINT fk_appointment_user
        FOREIGN KEY (user_id) REFERENCES `user` (user_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS pass_code (
    pass_code_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    pass_code VARCHAR(128) NOT NULL,
    validity VARCHAR(100) NOT NULL,
    PRIMARY KEY (pass_code_id),
    KEY idx_pass_code_user_id (user_id),
    CONSTRAINT fk_pass_code_user
        FOREIGN KEY (user_id) REFERENCES `user` (user_id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS log (
    log_id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    log_type VARCHAR(100) NOT NULL,
    log_description VARCHAR(500),
    log_time VARCHAR(32) NOT NULL,
    PRIMARY KEY (log_id),
    KEY idx_log_user_id (user_id),
    CONSTRAINT fk_log_user
        FOREIGN KEY (user_id) REFERENCES `user` (user_id)
        ON DELETE CASCADE
);
