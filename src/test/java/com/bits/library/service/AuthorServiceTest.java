package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.repository.AuthorRepository;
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
 * Unit tests for AuthorService using Mockito.
 */
@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author("George Orwell", "orwell@mail.com", "British", "Novelist");
        author1.setId(1L);

        author2 = new Author("Jane Austen", "austen@mail.com", "British", "Romance novelist");
        author2.setId(2L);
    }

    @Test
    @DisplayName("Should return all authors")
    void testGetAllAuthors() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> result = authorService.getAllAuthors();

        assertThat(result).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return author by ID")
    void testGetAuthorById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));

        Optional<Author> result = authorService.getAuthorById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("Should return empty when author not found")
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.getAuthorById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should save a new author")
    void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author saved = authorService.saveAuthor(author1);

        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(authorRepository, times(1)).save(author1);
    }

    @Test
    @DisplayName("Should throw exception on duplicate email")
    void testSaveAuthor_DuplicateEmail() {
        when(authorRepository.save(any(Author.class)))
                .thenThrow(new DataIntegrityViolationException("Duplicate"));

        assertThatThrownBy(() -> authorService.saveAuthor(author1))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("Should update an existing author")
    void testUpdateAuthor() {
        Author updatedData = new Author("George Orwell Updated", "orwell_new@mail.com", "British", "Updated bio");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author result = authorService.updateAuthor(1L, updatedData);

        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    @DisplayName("Should throw exception when updating non-existent author")
    void testUpdateAuthor_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.updateAuthor(99L, author1))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Author not found");
    }
}
