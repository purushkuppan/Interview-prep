package com.example.SpringReferesh.annototions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FieldWire {

    @Autowired
    @Qualifier("json")
    private BaseImpoter baseImpoter;

    public void printAll() {
        baseImpoter.importAll();
    }
}
