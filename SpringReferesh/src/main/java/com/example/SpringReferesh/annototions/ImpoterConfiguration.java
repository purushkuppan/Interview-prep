package com.example.SpringReferesh.annototions;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.example.SpringReferesh.annototions")
public class ImpoterConfiguration {

   /* @Bean(name = "csv")
    public BaseImpoter csvImpoter(){
        return new CsvImpoter();
    }

    @Bean
    @Primary
    public BaseImpoter jsonImpoter(){
        return new JsonImpoter();
    }

    @Bean
    public Employee employee(@Qualifier("company1") Company company){
        return new Employee(1, "purush", company);
    }

    @Bean

    public Company company1(){
        return new Company(1, "No Idea");
    }

    @Bean
    @Primary
    public Company company2(){
        return new Company(2, "No Idea");
    }*/
}
