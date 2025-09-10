package com.dandek.libratrack.LibraTrack.repository;


import com.dandek.libratrack.LibraTrack.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {



}
