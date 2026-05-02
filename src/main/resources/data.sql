-- =============================================
-- Sample Data: 10 Authors and 10 Books
-- =============================================

-- Insert 10 Authors
INSERT INTO authors (name, email, nationality, bio) VALUES
('George Orwell', 'george.orwell@mail.com', 'British', 'English novelist and essayist, known for Animal Farm and 1984.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Jane Austen', 'jane.austen@mail.com', 'British', 'English novelist known for her six major novels on the British landed gentry.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Mark Twain', 'mark.twain@mail.com', 'American', 'American writer, humorist, and lecturer, known as the father of American literature.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Leo Tolstoy', 'leo.tolstoy@mail.com', 'Russian', 'Russian writer regarded as one of the greatest authors of all time.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Gabriel Garcia Marquez', 'gabriel.marquez@mail.com', 'Colombian', 'Colombian novelist and Nobel Prize winner, known for magical realism.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Haruki Murakami', 'haruki.murakami@mail.com', 'Japanese', 'Japanese writer whose works have been translated into 50 languages.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Chimamanda Ngozi Adichie', 'chimamanda.adichie@mail.com', 'Nigerian', 'Nigerian writer whose works include novels, short stories, and nonfiction.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Paulo Coelho', 'paulo.coelho@mail.com', 'Brazilian', 'Brazilian lyricist and novelist, best known for The Alchemist.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Agatha Christie', 'agatha.christie@mail.com', 'British', 'English writer known for her detective novels and short story collections.');
INSERT INTO authors (name, email, nationality, bio) VALUES
('Fyodor Dostoevsky', 'fyodor.dostoevsky@mail.com', 'Russian', 'Russian novelist and philosopher, known for exploring human psychology.');

-- Insert 10 Books (linked to authors by author_id)
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('1984', '978-0451524935', 'Dystopian', 12.99, 1949, 1);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Pride and Prejudice', '978-0141439518', 'Romance', 9.99, 1813, 2);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Adventures of Huckleberry Finn', '978-0486280615', 'Adventure', 7.50, 1884, 3);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('War and Peace', '978-0199232765', 'Historical Fiction', 15.99, 1869, 4);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('One Hundred Years of Solitude', '978-0060883287', 'Magical Realism', 14.50, 1967, 5);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Norwegian Wood', '978-0375704024', 'Literary Fiction', 11.99, 1987, 6);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Half of a Yellow Sun', '978-1400095209', 'Historical Fiction', 13.99, 2006, 7);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('The Alchemist', '978-0062315007', 'Fiction', 10.99, 1988, 8);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Murder on the Orient Express', '978-0062693662', 'Mystery', 8.99, 1934, 9);
INSERT INTO books (title, isbn, genre, price, publication_year, author_id) VALUES
('Crime and Punishment', '978-0486415871', 'Philosophical Fiction', 6.99, 1866, 10);
