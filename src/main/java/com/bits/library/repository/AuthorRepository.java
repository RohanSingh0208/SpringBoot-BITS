package com.bits.library.repository;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Author entity.
 * Extends JpaRepository for standard CRUD operations.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find author by email address.
     */
    Optional<Author> findByEmail(String email);

    /**
     * Find authors by nationality.
     */
    List<Author> findByNationality(String nationality);

    /**
     * Custom JPQL query: Inner join between Author and Book entities.
     * Returns a list of BookAuthorDTO with combined data.
     */
    @Query("SELECT new com.bits.library.dto.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.genre, b.price, b.publicationYear, " +
           "a.id, a.name, a.email, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthors();
}
