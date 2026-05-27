package org.example.bai01_ss12.service.impl;

import org.example.bai01_ss12.exception.ResourceNotFoundException;
import org.example.bai01_ss12.model.Book;
import org.example.bai01_ss12.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookServiceImpl implements BookService {
    private final List<Book> books = new ArrayList<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id = " + id));
    }

    @Override
    public Book save(Book book) {
        book.setId(idGenerator.incrementAndGet());
        books.add(book);
        return book;
    }

    @Override
    public Book update(Long id, Book newBook) {
        Book oldBook = findById(id);

        oldBook.setTitle(newBook.getTitle());
        oldBook.setAuthor(newBook.getAuthor());
        oldBook.setPrice(newBook.getPrice());

        return oldBook;
    }

    @Override
    public void delete(Long id) {
        Book book = findById(id);
        books.remove(book);
    }
}
