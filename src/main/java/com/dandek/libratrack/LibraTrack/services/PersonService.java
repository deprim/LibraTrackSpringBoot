package com.dandek.libratrack.LibraTrack.services;


import com.dandek.libratrack.LibraTrack.model.Book;
import com.dandek.libratrack.LibraTrack.model.Person;
import com.dandek.libratrack.LibraTrack.repository.BookRepository;
import com.dandek.libratrack.LibraTrack.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
@Transactional(readOnly = true)
public class PersonService {

    private final PersonRepository personRepository;
    private final BookRepository bookRepository;

    @Autowired
    public PersonService(PersonRepository personRepository, BookRepository bookRepository) {
        this.personRepository = personRepository;
        this.bookRepository = bookRepository;
    }


    public List<Person> showAllPersons() {
        return personRepository.findAll();
    }

    @Transactional
    public void createPerson(Person person) {
        personRepository.save(person);
    }

    public Person displayPerson(int id) {

        Optional<Person> foundPerson = personRepository.findById(id);
        return foundPerson.orElse(null);

    }

    @Transactional
    public void updatePerson(Person updatedPerson, int id) {
        updatedPerson.setPersonId(id);
        personRepository.save(updatedPerson);
    }

    @Transactional
    public void deletePerson(int id) {
        personRepository.deleteById(id);
    }

    public List<Book> showOwnedBooks(int personId) {
        Optional<Person> person = personRepository.findById(personId);
        List<Book> ownedBooks = bookRepository.findByPerson(person.orElse(null));
        for (Book book : ownedBooks) {
            if (book.getBookWasTaken().plusDays(10).isAfter(LocalDateTime.now())){
                book.setBookIsOverdue(true);
            }
        }
        return ownedBooks;

    }


}
