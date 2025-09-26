package com.example.SpringReferesh.annototions;

import org.springframework.stereotype.Component;

@Component("json")
public class JsonImpoter implements BaseImpoter {

    public void importAll(){
        System.out.println("Import all jsonfile file");
    }
}
