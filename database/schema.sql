DROP DATABASE IF EXISTS library;
CREATE DATABASE library CHARACTER SET utf8mb4;
USE library;

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    password_hash VARCHAR(200) NOT NULL,
    full_name VARCHAR(100) NOT NULL
);

CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    total_copies INT NOT NULL DEFAULT 1,
    available_copies INT NOT NULL DEFAULT 1,
    CHECK (total_copies >= 0),
    CHECK (available_copies >= 0 AND available_copies <= total_copies)
);

CREATE TABLE members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    joined_date DATE NOT NULL DEFAULT (CURRENT_DATE)
);

CREATE TABLE loans (
    loan_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id),
    CHECK (due_date >= borrow_date)
);

INSERT INTO users (username, password_hash, full_name) VALUES
('admin', 'HHqOTbqyJK6NRWqIGbNsQQ==:YKPZOH/IW9bb18AWHVdaRqOB9yibOOD3rUyZHLwVwRY=', 'Librarian');

INSERT INTO books (title, author, category, total_copies, available_copies) VALUES
('Clean Code', 'Robert Martin', 'Programming', 3, 3),
('Head First Java', 'Kathy Sierra', 'Programming', 2, 2),
('Database System Concepts', 'Abraham Silberschatz', 'Databases', 2, 2),
('The Alchemist', 'Paulo Coelho', 'Novel', 4, 4),
('Atomic Habits', 'James Clear', 'Self Development', 3, 3),
('A Brief History of Time', 'Stephen Hawking', 'Science', 1, 1),
('Introduction to Algorithms', 'Thomas Cormen', 'Programming', 2, 2),
('The Little Prince', 'Antoine de Saint-Exupery', 'Novel', 2, 2);

INSERT INTO members (full_name, phone, email) VALUES
('Mona Hassan', '01012345678', 'mona@example.com'),
('Ahmed Samir', '01111111111', 'ahmed@example.com'),
('Sara Mahmoud', '01222222222', NULL);
