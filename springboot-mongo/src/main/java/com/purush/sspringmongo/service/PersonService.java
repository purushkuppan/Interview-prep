package com.purush.sspringmongo.service;

import com.purush.sspringmongo.collection.Person;

import java.util.List;

public interface PersonService {
    Person addPerson(Person person);

    List<Person> getPersonsByName(String name);

    List<Person> getAllPersons();

    List<Person> getByAge(Integer minAge, Integer maxAge);
}
