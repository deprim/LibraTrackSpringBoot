package com.dandek.libratrack.LibraTrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "book")
public class Book {

    @Column(name = "book_id")
    @NotNull
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookId;

    @Column(name = "title")
    @NotEmpty(message = "Title field can't be empty")
    private String title;

    @Column(name = "author")
    @NotEmpty(message = "Author field can't be empty")
    private String author;

    @Column(name = "year_of_publication")
    @NotNull(message = "Year of publication field can't be empty")
    private int yearOfPublication;

    @Column(name = "book_taken_day")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDateTime bookWasTaken;

    @Transient
    private boolean bookIsOverdue;

    @ManyToOne
    @JoinColumn(name = "person_id", referencedColumnName = "person_id")
    private Person person;

    public Book(String title, String author, int yearOfPublication, Person person, LocalDateTime bookWasTaken, boolean bookIsOverdue) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
        this.person = person;
        this.bookWasTaken = bookWasTaken;
        this.bookIsOverdue = bookIsOverdue;
    }

    public Book(){

    }

    @NotNull
    public int getBookId() {
        return bookId;
    }

    public void setBookId(@NotNull int bookId) {
        this.bookId = bookId;
    }

    public @NotEmpty(message = "Title field can't be empty") String getTitle() {
        return title;
    }

    public void setTitle(@NotEmpty(message = "Title field can't be empty") String title) {
        this.title = title;
    }

    public @NotEmpty(message = "Author field can't be empty") String getAuthor() {
        return author;
    }

    public void setAuthor(@NotEmpty(message = "Author field can't be empty") String author) {
        this.author = author;
    }

    @NotNull(message = "Year of publication field can't be empty")
    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(@NotNull(message = "Year of publication field can't be empty") int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public LocalDateTime getBookWasTaken() {
        return bookWasTaken;
    }

    public void setBookWasTaken(LocalDateTime bookWasTaken) {
        this.bookWasTaken = bookWasTaken;
    }

    public boolean isBookIsOverdue() {
        return bookIsOverdue;
    }

    public void setBookIsOverdue(boolean bookIsOverdue) {
        this.bookIsOverdue = bookIsOverdue;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", yearOfPublication=" + yearOfPublication +
                ", bookWasTaken=" + bookWasTaken +
                ", bookIsOverdue=" + bookIsOverdue +
                ", person=" + person +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return yearOfPublication == book.yearOfPublication && Objects.equals(title, book.title) && Objects.equals(author, book.author) && Objects.equals(person, book.person);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, yearOfPublication, person);
    }
}
