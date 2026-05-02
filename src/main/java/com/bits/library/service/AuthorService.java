package com.bits.library.service;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Author entity.
 * Handles business logic and integrates with the repository layer.
 */
@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /**
     * Get all authors.
     */
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    /**
     * Get author by ID.
     */
    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    /**
     * Save a new author. Throws exception on integrity violation (e.g., duplicate email).
     */
    public Author saveAuthor(Author author) {
        try {
            return authorRepository.save(author);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                "Could not save author. An author with email '" + author.getEmail() + "' may already exist.");
        }
    }

    /**
     * Update an existing author.
     */
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author existing = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));

        existing.setName(updatedAuthor.getName());
        existing.setEmail(updatedAuthor.getEmail());
        existing.setNationality(updatedAuthor.getNationality());
        existing.setBio(updatedAuthor.getBio());

        try {
            return authorRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                "Could not update author. Email '" + updatedAuthor.getEmail() + "' may already be in use.");
        }
    }

    /**
     * Get all books with their authors using inner join query.
     */
    public List<BookAuthorDTO> getAllBooksWithAuthors() {
        return authorRepository.findAllBooksWithAuthors();
    }
}
