package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Book> getAll() {
        return repository.findAll();
    }

    // GET BY ID
    public Book getById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Book not found: " + id));
    }

    // CREATE
    public Book create(Book book) {
        return repository.save(book);
    }

    // UPDATE
    public Book update(Long id, Book updatedBook) {
        Book existing = getById(id);
        existing.setTitle(updatedBook.getTitle());
        existing.setAuthor(updatedBook.getAuthor());
        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
