package com.purush.sspringmongo.controller;

import com.purush.sspringmongo.collection.Person;
import com.purush.sspringmongo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonService personService;

    @PostMapping
    public Person addPerson(@RequestBody Person person){
        return personService.addPerson(person);
    }

    @GetMapping("/search")
    public List<Person> getPersonsByName(@RequestParam("name") String name){
        return personService.getPersonsByName(name);
    }

    @GetMapping
    public List<Person> getAllPersons(){
        return personService.getAllPersons();
    }

    @GetMapping("/search/age")
    public List<Person> getByAge(@RequestParam("min") Integer minAge, @RequestParam("max") Integer maxAge){
        return personService.getByAge(minAge, maxAge);
    }
}
