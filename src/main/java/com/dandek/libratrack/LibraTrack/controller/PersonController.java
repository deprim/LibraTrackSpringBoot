package com.dandek.libratrack.LibraTrack.controller;



import com.dandek.libratrack.LibraTrack.model.Person;
import com.dandek.libratrack.LibraTrack.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/people")
public class PersonController {


    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping()
    public String allPeoplePage(Model model) {

        model.addAttribute("people", personService.showAllPersons());
        return "people/people";
    }

    @GetMapping("/new")
    public String newPeoplePage(Model model) {
        model.addAttribute("person", new Person());
        return "/people/new";
    }

    @PatchMapping()
    public String createPerson(@ModelAttribute("person") @Valid Person person,
                                BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "/people/new";
        } else {
            personService.createPerson(person);
            return "redirect:/people";
        }


    }

    @GetMapping("/{id}")
    public String personPage(@PathVariable("id") int id,
                             Model model) {
        model.addAttribute("person", personService.displayPerson(id));
        model.addAttribute("booksOwned", personService.showOwnedBooks(id));
        return "/people/show";

    }

    @GetMapping("/{id}/edit")
    public String editPersonPage(Model model,
                                 @PathVariable("id") int id) {

        model.addAttribute("person", personService.displayPerson(id));
        return "/people/edit";


    }

    @PatchMapping("/{id}")
    public String editPerson(@PathVariable("id") int id,
                             @ModelAttribute("person") @Valid Person person,
                             BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "/people/edit";
        } else {
            personService.updatePerson(person, id);
            return "redirect:/people";
        }

    }

    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable("id") int id) {

        personService.deletePerson(id);
        return "redirect:/people";

    }




}
