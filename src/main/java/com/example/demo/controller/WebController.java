package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PeopleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class WebController {
    private final PeopleService service;

    public WebController(PeopleService service) {
        this.service=service;
    }

    @GetMapping("/people")
    public String list(Model model){
        model.addAttribute("people", service.getPeople());
        return "people";
    }

    @GetMapping("/person/{id}")
    public String person(@PathVariable int id, Model model) {
        model.addAttribute("person", service.getPerson(id));
        return "person";
    }

    @GetMapping("/add")
    public String addPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "edit";
    }
    
    @GetMapping("/save")
    public String savePerson(Person person) {
        service.addPerson(person);
        return "redirect:/People";
    }
    
}
