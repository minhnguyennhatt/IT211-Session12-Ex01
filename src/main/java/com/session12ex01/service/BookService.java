package com.session12ex01.service;

import com.session12ex01.exception.BookNotFoundException;
import com.session12ex01.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong currentId = new AtomicLong(0);

    public BookService() {
        books.add(new Book(currentId.incrementAndGet(), "Clean Code", "Robert C. Martin", 250000.0));
        books.add(new Book(currentId.incrementAndGet(), "Effective Java", "Joshua Bloch", 300000.0));
        books.add(new Book(currentId.incrementAndGet(), "Spring Boot in Action", "Craig Walls", 280000.0));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Không tìm thấy sách có id = " + id));
    }

    public Book createBook(Book book) {
        book.setId(currentId.incrementAndGet());
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book newBook) {
        Book oldBook = getBookById(id);

        oldBook.setTitle(newBook.getTitle());
        oldBook.setAuthor(newBook.getAuthor());
        oldBook.setPrice(newBook.getPrice());

        return oldBook;
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }
}
