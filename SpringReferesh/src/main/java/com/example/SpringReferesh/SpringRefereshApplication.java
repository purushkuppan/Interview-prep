package com.example.SpringReferesh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

@SpringBootApplication
public class SpringRefereshApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRefereshApplication.class, args);
        runnable.run();
	}

    static Runnable runnable = () -> System.out.println("Hello World!");
    List<String> names = Arrays.asList("Alice", "Bob");


}
