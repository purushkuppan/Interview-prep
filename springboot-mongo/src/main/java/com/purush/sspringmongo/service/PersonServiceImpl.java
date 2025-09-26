package com.purush.sspringmongo.service;

import com.purush.sspringmongo.collection.Person;
import com.purush.sspringmongo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonRepository personRepository;

    @Override
    public Person addPerson(Person person) {
        return personRepository.save(person);
    }

    @Override
    public List<Person> getPersonsByName(String name) {
        return personRepository.findByFirstNameStartsWith(name);
    }

    @Override
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @Override
    public List<Person> getByAge(Integer minAge, Integer maxAge) {
        return personRepository.findPersonsByAgeRange(minAge, maxAge);
    }
}
