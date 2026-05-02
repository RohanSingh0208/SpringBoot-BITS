package com.bits.library.repository;

import com.bits.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository for standard CRUD operations.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Find book by ISBN.
     */
    Optional<Book> findByIsbn(String isbn);

    /**
     * Find books by genre.
     */
    List<Book> findByGenre(String genre);

    /**
     * Find books by author ID.
     */
    List<Book> findByAuthorId(Long authorId);

    /**
     * Custom query: Find books by author name using inner join.
     */
    @Query("SELECT b FROM Book b INNER JOIN b.author a WHERE a.name = :authorName")
    List<Book> findBooksByAuthorName(@Param("authorName") String authorName);
}
