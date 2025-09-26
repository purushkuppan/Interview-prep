package com.example.SpringReferesh.annototions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ConstructWire {
    private BaseImpoter baseImpoter;

    @Autowired
    public ConstructWire(@Qualifier("json") BaseImpoter baseImpoter) {
        this.baseImpoter = baseImpoter;
    }
    public void printAll() {
        baseImpoter.importAll();
    }

}
