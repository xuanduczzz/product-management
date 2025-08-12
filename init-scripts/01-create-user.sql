-- Script chạy với user bookuser đã được tạo sẵn bởi Oracle container
-- Không cần tạo user vì đã được setup trong environment variables

-- Tạo bảng books mẫu
CREATE TABLE books (
    id NUMBER(10) PRIMARY KEY,
    title VARCHAR2(255) NOT NULL,
    author VARCHAR2(255) NOT NULL,
    isbn VARCHAR2(20) UNIQUE,
    price NUMBER(10,2),
    publication_date DATE,
    description CLOB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tạo sequence cho ID
CREATE SEQUENCE books_seq START WITH 1 INCREMENT BY 1;

-- Tạo trigger để tự động tăng ID
CREATE OR REPLACE TRIGGER books_id_trigger
    BEFORE INSERT ON books
    FOR EACH ROW
BEGIN
    IF :NEW.id IS NULL THEN
        :NEW.id := books_seq.NEXTVAL;
    END IF;
END;
/

-- Chèn dữ liệu mẫu
INSERT INTO books (title, author, isbn, price, publication_date, description) VALUES 
('Spring Boot in Action', 'Craig Walls', '978-1617292545', 45.99, DATE '2018-12-01', 'Comprehensive guide to Spring Boot development');

INSERT INTO books (title, author, isbn, price, publication_date, description) VALUES 
('Java: The Complete Reference', 'Herbert Schildt', '978-1260440232', 55.99, DATE '2020-03-15', 'Complete reference for Java programming');

INSERT INTO books (title, author, isbn, price, publication_date, description) VALUES 
('Oracle Database 21c', 'Bob Bryla', '978-1260461435', 65.99, DATE '2021-06-10', 'Advanced Oracle Database administration');

COMMIT;

EXIT;
