package com.bits.library.controller;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for handling Author-related HTTP requests.
 * Maps to JSP views for creating, reading, and updating authors.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * Display list of all authors.
     */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        return "authors";
    }

    /**
     * Show the form to add a new author.
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        return "author-form";
    }

    /**
     * Handle the form submission to save a new author.
     */
    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult result,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        if (result.hasErrors()) {
            return "author-form";
        }

        try {
            authorService.saveAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author added successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "author-form";
        }
    }

    /**
     * Show the form to update an existing author.
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Author author = authorService.getAuthorById(id)
                .orElse(null);

        if (author == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Author not found with ID: " + id);
            return "redirect:/authors";
        }

        model.addAttribute("author", author);
        return "author-update";
    }

    /**
     * Handle the update request for an author.
     */
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (result.hasErrors()) {
            return "author-update";
        }

        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "author-update";
        }
    }

    /**
     * Display all books with their authors (inner join result).
     */
    @GetMapping("/books-with-authors")
    public String listBooksWithAuthors(Model model) {
        List<BookAuthorDTO> booksWithAuthors = authorService.getAllBooksWithAuthors();
        model.addAttribute("booksWithAuthors", booksWithAuthors);
        return "book-author-list";
    }
}
