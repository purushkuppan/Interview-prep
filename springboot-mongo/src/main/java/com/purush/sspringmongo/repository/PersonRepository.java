package com.purush.sspringmongo.repository;

import com.purush.sspringmongo.collection.Person;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends MongoRepository<Person, String> {
    List<Person> findByFirstNameStartsWith(String name);

    List<Person> findByAgeBetween(Integer ageAfter, Integer ageBefore);

    // Using @Query explicitly
    @Query("{ 'age': { $gte: ?0, $lte: ?1 } }")
    List<Person> findPersonsByAgeRange(Integer ageAfter, Integer ageBefore);
}
