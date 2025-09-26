package com.purush.springsecurity.controller;

import com.purush.springsecurity.User;
import com.purush.springsecurity.repository.RegistorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private RegistorRepository registorRepository;

    @PostMapping
    public User register(@RequestBody User user){
        return registorRepository.save(user);
    }

}
