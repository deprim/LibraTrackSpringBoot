package com.dandek.libratrack.LibraTrack.services;


import com.dandek.libratrack.LibraTrack.model.Book;
import com.dandek.libratrack.LibraTrack.model.Person;
import com.dandek.libratrack.LibraTrack.repository.BookRepository;
import com.dandek.libratrack.LibraTrack.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;
    private final PersonRepository personRepository;

    @Autowired
    public BookService(BookRepository bookRepository, PersonRepository personRepository) {
        this.bookRepository = bookRepository;
        this.personRepository = personRepository;
    }


    public List<Book> showAllBooks(int page, int booksCount, String sorted) {

        if (sorted.equals("true")) {
            return bookRepository.findAll(PageRequest.of(page, booksCount, Sort.by("yearOfPublication").ascending())).getContent();
        } else {
            return bookRepository.findAll(PageRequest.of(page, booksCount)).getContent();
        }
    }

    @Transactional
    public void createBook(Book book) {
        bookRepository.save(book);
    }

    public Book displayBook(int id) {
        Optional<Book> foundBook = bookRepository.findById(id);
        return foundBook.orElseThrow();
    }

    public Person displayBookOwner(int id) {
        Book book = bookRepository.findById(id).orElse(null);

        return book.getPerson();
    }

    @Transactional
    public void updateBook(Book updatedBook, int id) {
        updatedBook.setBookId(id);
        bookRepository.save(updatedBook);
    }

    @Transactional
    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }

    @Transactional
    public void assignBook(int bookId, int personId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent()) {
            Person newPerson = personRepository.findById(personId).orElse(null);
            book.get().setPerson(newPerson);
            book.get().setBookWasTaken(LocalDateTime.now());
            bookRepository.save(book.get());
        }
    }

    @Transactional
    public void deassignBook(int bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);

        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            Person person = book.getPerson();

            if (person != null) {
                person.getBooks().remove(book); // двусторонняя связь
                book.setPerson(null);            // главное: разрываем FK
                book.setBookWasTaken(null);
                bookRepository.save(book);
            }
        }
    }

    public List<Book> searchBook(String query) {

        return bookRepository.findByTitleLikeIgnoreCase(query + "%");

    }

    }



