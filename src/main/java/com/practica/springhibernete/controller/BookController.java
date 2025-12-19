package com.practica.springhibernete.controller;

import com.practica.springhibernete.model.Book;
import com.practica.springhibernete.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return ResponseEntity.ok().body(bookService.addBook(book));
    }

    @GetMapping("/book/{Id}")
    public ResponseEntity<Book> getBookBy(@PathVariable Long Id) {
        return ResponseEntity.ok().body(bookService.getBookById(Id));
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok().body(bookService.getAllBooks());
    }

    @PutMapping("/updateBook/{Id}")
    public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable Long Id ) {
        return ResponseEntity.ok().body(bookService.updateBook(book, Id));
    }

    @DeleteMapping("/deleteBook/{Id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long Id) {
        bookService.deleteBookById(Id);
        return ResponseEntity.ok().build();
    }


}
