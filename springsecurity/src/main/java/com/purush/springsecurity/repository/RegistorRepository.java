package com.purush.springsecurity.repository;

import com.purush.springsecurity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistorRepository extends JpaRepository<User,Integer> {
}
