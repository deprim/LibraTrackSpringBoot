package com.dandek.libratrack.LibraTrack.controller;



import com.dandek.libratrack.LibraTrack.model.Book;
import com.dandek.libratrack.LibraTrack.model.Person;
import com.dandek.libratrack.LibraTrack.services.BookService;
import com.dandek.libratrack.LibraTrack.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {


    private final BookService bookService;
    private final PersonService personService;

    @Autowired
    public BookController(BookService bookService, PersonService personService) {
        this.bookService = bookService;
        this.personService = personService;
    }

    @GetMapping()
    public String allBooksPage(Model model,
                               @RequestParam(value = "page", required = false, defaultValue = "0") Integer page,
                               @RequestParam(value = "books_per_page", required = false, defaultValue = "10") Integer booksCount,
                               @RequestParam(value = "sort_by_year", required = false, defaultValue = "false") String sorted) {


        model.addAttribute("books", bookService.showAllBooks(page, booksCount, sorted));
        return "/books/books";

    }

    @GetMapping("/new")
    public String newBookPage(Model model) {
        model.addAttribute("book", new Book());
        return "/books/new";
    }

    @PatchMapping()
    public String createBookPage(@ModelAttribute("book") @Valid Book book,
                                 BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "/books/new";
        } else {
            bookService.createBook(book);
            return "redirect:/books";
        }


    }

    @GetMapping("/{id}")
    public String showBookPage(@PathVariable("id") int id,
                               @ModelAttribute("person") Person person,
                               Model model) {
        // get book info
        model.addAttribute("book", bookService.displayBook(id));
        // get person owner info
        model.addAttribute("bookOwner", bookService.displayBookOwner(id));
        // get all people list for option select thing
        model.addAttribute("peopleList", personService.showAllPersons());
        return "/books/show";

    }

    @GetMapping("/{id}/edit")
    public String editBookPage(@PathVariable("id") int id,
                               Model model) {

        model.addAttribute("book", bookService.displayBook(id));
        return "/books/edit";

    }

    @PatchMapping("/{id}")
    public String editBook(@PathVariable("id") int id,
                           @ModelAttribute("book") @Valid Book book,
                           BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "/books/edit";
        } else {
            bookService.updateBook(book, id);
            return "redirect:/books";
        }

    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable("id") int id) {

        bookService.deleteBook(id);
        return "redirect:/books";
    }

    @PostMapping("/{id}/assign")
    public String assignBook(@PathVariable("id") int id,
                             @ModelAttribute("person") Person person) {

            bookService.assignBook(id, person.getPersonId());
            return "redirect:/books";

    }


    @PostMapping("/{id}/deassign")
    public String deassignBook(@PathVariable("id") int id,
                               @ModelAttribute("person") Person person) {

            bookService.deassignBook(id);
            return "redirect:/books";

    }

    @GetMapping("/search")
    public String searchPage(Model model,
                             @RequestParam(value = "query", required = false) String query) {
        if (query != null && !query.isBlank()) {
            model.addAttribute("books", bookService.searchBook(query));
            model.addAttribute("searchAction", true);
        } else {
            model.addAttribute("books", List.of()); // пустой список
        }
        model.addAttribute("query", query);

        return "books/search"; // слэш впереди не нужен
    }












}
