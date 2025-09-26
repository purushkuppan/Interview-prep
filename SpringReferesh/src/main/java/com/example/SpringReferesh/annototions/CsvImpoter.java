package com.example.SpringReferesh.annototions;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CsvImpoter implements BaseImpoter {

    public void importAll(){
        System.out.println("Import all scv file");
    }
}
