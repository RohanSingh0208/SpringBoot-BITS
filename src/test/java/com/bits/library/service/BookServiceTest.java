package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookService using Mockito.
 */
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Author testAuthor;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        testAuthor = new Author("George Orwell", "orwell@mail.com", "British", "Novelist");
        testAuthor.setId(1L);

        book1 = new Book("1984", "978-0451524935", "Dystopian", 12.99, 1949, testAuthor);
        book1.setId(1L);

        book2 = new Book("Animal Farm", "978-0451526342", "Satire", 8.99, 1945, testAuthor);
        book2.setId(2L);
    }

    @Test
    @DisplayName("Should return all books")
    void testGetAllBooks() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.getAllBooks();

        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return book by ID")
    void testGetBookById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Optional<Book> result = bookService.getBookById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("Should return empty when book not found")
    void testGetBookById_NotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Book> result = bookService.getBookById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should save a new book")
    void testSaveBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book saved = bookService.saveBook(book1);

        assertThat(saved.getTitle()).isEqualTo("1984");
        assertThat(saved.getIsbn()).isEqualTo("978-0451524935");
        verify(bookRepository, times(1)).save(book1);
    }

    @Test
    @DisplayName("Should throw exception on duplicate ISBN")
    void testSaveBook_DuplicateIsbn() {
        when(bookRepository.save(any(Book.class)))
                .thenThrow(new DataIntegrityViolationException("Duplicate ISBN"));

        assertThatThrownBy(() -> bookService.saveBook(book1))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("Should update an existing book")
    void testUpdateBook() {
        Book updatedData = new Book("1984 Updated", "978-0451524935", "Dystopian", 15.99, 1949, testAuthor);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book result = bookService.updateBook(1L, updatedData);

        verify(bookRepository, times(1)).findById(1L);
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Should throw exception when updating non-existent book")
    void testUpdateBook_NotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.updateBook(99L, book1))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Book not found");
    }

    @Test
    @DisplayName("Should find books by author name")
    void testGetBooksByAuthorName() {
        when(bookRepository.findBooksByAuthorName("George Orwell"))
                .thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.getBooksByAuthorName("George Orwell");

        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findBooksByAuthorName("George Orwell");
    }
}
