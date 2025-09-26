package com.example.SpringReferesh.annototions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MethodWire {

    private BaseImpoter baseImpoter;

    @Autowired
    @Qualifier("json")
    public void setBaseImpoter(BaseImpoter baseImpoter) {
        this.baseImpoter = baseImpoter;
    }

    public void printAll() {
        baseImpoter.importAll();
    }
}
