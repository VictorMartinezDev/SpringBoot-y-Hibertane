package com.practica.springhibernete.service;

import com.practica.springhibernete.HibernateUtil;
import com.practica.springhibernete.model.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    //agregar un libro
    public Book addBook(Book book) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();
        session.save(book);
        transaction.commit();
        return book;
    }

    public Book updateBook(Book book, Long id) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();
        Book book1 = session.get(Book.class, id);
        if(book1 != null){
            book1.setTitle(book.getTitle());
            book1.setAuthor(book.getAuthor());
            book1.setPrice(book.getPrice());
            session.update(book1);
        }
        transaction.commit();
        return book1;
    }

    public Book getBookById(Long id) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();
        Book book = session.get(Book.class, id);
        transaction.commit();
        return book;
    }

    public List<Book> getAllBooks() {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();
        List<Book> books = session.createQuery("from Book").list();
        transaction.commit();
        return books;
    }

    public void deleteBookById(Long id) {
        Session session = HibernateUtil.getSessionFactory().getCurrentSession();
        Transaction transaction = session.beginTransaction();
        Book book = session.get(Book.class, id);
        if (book != null) {
            session.delete(book);
        }
        transaction.commit();
    }
}
