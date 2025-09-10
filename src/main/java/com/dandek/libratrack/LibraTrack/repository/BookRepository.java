package com.dandek.libratrack.LibraTrack.repository;


import com.dandek.libratrack.LibraTrack.model.Book;
import com.dandek.libratrack.LibraTrack.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findByPerson(Person person);

    List<Book> findByTitleLikeIgnoreCase(String title);


}
