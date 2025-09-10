package com.dandek.libratrack.LibraTrack.model;

import jakarta.persistence.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "person")
public class Person {


    @NotNull
    @Column(name = "person_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int personId;

    @Column(name = "name")
    @NotEmpty(message = "Name can't be empty")
    private String name;

    @Column(name = "year_of_birth")
    @Min(value = 1900, message = "Please enter your real birth date")
    @Max(value = 2025, message = "Please enter your real birth date")
    @NotNull(message = "Year can't be empty")
    private int year_of_birth;

    @OneToMany(mappedBy = "person")
    private List<Book> books;





    public Person(String name, int year_of_birth, List<Book> books) {
        this.name = name;
        this.year_of_birth = year_of_birth;
        this.books = books;
    }

    public Person() {

    }


    @NotNull
    public int getPersonId() {
        return personId;
    }

    public void setPersonId(@NotNull int personId) {
        this.personId = personId;
    }

    public int getYear_of_birth() {
        return year_of_birth;
    }

    public void setYear_of_birth(@Min(value = 1900, message = "Please enter your real birth date") @Max(value = 2025, message = "Please enter your real birth date") @NotEmpty(message = "Year can't be empty") int year_of_birth) {
        this.year_of_birth = year_of_birth;
    }

    public @NotEmpty(message = "Name can't be empty") String getName() {
        return name;
    }

    public void setName(@NotEmpty(message = "Name can't be empty") String name) {
        this.name = name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return year_of_birth == person.year_of_birth && Objects.equals(name, person.name) && Objects.equals(books, person.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, year_of_birth, books);
    }
}
