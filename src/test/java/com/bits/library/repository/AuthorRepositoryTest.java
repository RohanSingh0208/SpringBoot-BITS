package com.bits.library.repository;

import com.bits.library.entity.Author;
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
 * Unit tests for AuthorRepository.
 * Uses @DataJpaTest for an in-memory database with JPA auto-configuration.
 */
@DataJpaTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        // Clear any pre-loaded data
        authorRepository.deleteAll();

        testAuthor = new Author("J.K. Rowling", "jk.rowling@mail.com", "British",
                "Author of Harry Potter series");
        authorRepository.save(testAuthor);
    }

    @Test
    @DisplayName("Should save and retrieve an author by ID")
    void testFindById() {
        Optional<Author> found = authorRepository.findById(testAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("J.K. Rowling");
    }

    @Test
    @DisplayName("Should find author by email")
    void testFindByEmail() {
        Optional<Author> found = authorRepository.findByEmail("jk.rowling@mail.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("J.K. Rowling");
    }

    @Test
    @DisplayName("Should return empty when email not found")
    void testFindByEmail_NotFound() {
        Optional<Author> found = authorRepository.findByEmail("nonexistent@mail.com");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Should find authors by nationality")
    void testFindByNationality() {
        Author author2 = new Author("Charles Dickens", "dickens@mail.com", "British", "Victorian novelist");
        authorRepository.save(author2);

        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(2);
    }

    @Test
    @DisplayName("Should return all authors")
    void testFindAll() {
        Author author2 = new Author("Stephen King", "sking@mail.com", "American", "Horror novelist");
        authorRepository.save(author2);

        List<Author> all = authorRepository.findAll();
        assertThat(all).hasSize(2);
    }

    @Test
    @DisplayName("Should update author details")
    void testUpdateAuthor() {
        testAuthor.setName("J.K. Rowling Updated");
        testAuthor.setNationality("British-Updated");
        Author updated = authorRepository.save(testAuthor);

        assertThat(updated.getName()).isEqualTo("J.K. Rowling Updated");
        assertThat(updated.getNationality()).isEqualTo("British-Updated");
    }

    @Test
    @DisplayName("Should save author with all fields")
    void testSaveAuthorWithAllFields() {
        Author newAuthor = new Author("Test Author", "test@mail.com", "Indian",
                "Test bio for the author");
        Author saved = authorRepository.save(newAuthor);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Test Author");
        assertThat(saved.getEmail()).isEqualTo("test@mail.com");
        assertThat(saved.getNationality()).isEqualTo("Indian");
        assertThat(saved.getBio()).isEqualTo("Test bio for the author");
    }
}
