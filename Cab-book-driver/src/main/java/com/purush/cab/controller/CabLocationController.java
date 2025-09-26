package com.purush.cab.controller;

import com.purush.cab.service.CabLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.IntStream;

import static java.lang.Thread.sleep;

@RestController
@RequestMapping("/location")
public class CabLocationController {

    @Autowired
    public CabLocationService cabLocationService;

    @PutMapping
    public ResponseEntity updateLocation() {

        IntStream.range(0,100).forEach(i->{
            cabLocationService.updateCabLocation(Math.random()+"       ---         "+ Math.random());
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        return new ResponseEntity<>(Map.of("Message", "Location updated"), HttpStatus.OK);
    }

}
