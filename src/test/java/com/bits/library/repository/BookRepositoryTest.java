package com.bits.library.repository;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for BookRepository.
 * Uses @DataJpaTest for an in-memory database with JPA auto-configuration.
 */
@DataJpaTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;
    private Book testBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        testAuthor = new Author("George Orwell", "orwell@mail.com", "British", "Dystopian novelist");
        authorRepository.save(testAuthor);

        testBook = new Book("1984", "978-0451524935", "Dystopian", 12.99, 1949, testAuthor);
        bookRepository.save(testBook);
    }

    @Test
    @DisplayName("Should save and retrieve a book by ID")
    void testFindById() {
        Optional<Book> found = bookRepository.findById(testBook.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Should find book by ISBN")
    void testFindByIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("978-0451524935");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Should return empty when ISBN not found")
    void testFindByIsbn_NotFound() {
        Optional<Book> found = bookRepository.findByIsbn("000-0000000000");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Should find books by genre")
    void testFindByGenre() {
        List<Book> dystopian = bookRepository.findByGenre("Dystopian");
        assertThat(dystopian).hasSize(1);
        assertThat(dystopian.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Should find books by author ID")
    void testFindByAuthorId() {
        List<Book> books = bookRepository.findByAuthorId(testAuthor.getId());
        assertThat(books).hasSize(1);
    }

    @Test
    @DisplayName("Should find books by author name using custom inner join query")
    void testFindBooksByAuthorName() {
        List<Book> books = bookRepository.findBooksByAuthorName("George Orwell");
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Should return empty list for non-existent author name")
    void testFindBooksByAuthorName_NotFound() {
        List<Book> books = bookRepository.findBooksByAuthorName("Unknown Author");
        assertThat(books).isEmpty();
    }

    @Test
    @DisplayName("Should update book details")
    void testUpdateBook() {
        testBook.setTitle("1984 - Updated Edition");
        testBook.setPrice(15.99);
        Book updated = bookRepository.save(testBook);

        assertThat(updated.getTitle()).isEqualTo("1984 - Updated Edition");
        assertThat(updated.getPrice()).isEqualTo(15.99);
    }

    @Test
    @DisplayName("Should return all books")
    void testFindAll() {
        Book book2 = new Book("Animal Farm", "978-0451526342", "Satire", 8.99, 1945, testAuthor);
        bookRepository.save(book2);

        List<Book> all = bookRepository.findAll();
        assertThat(all).hasSize(2);
    }
}
