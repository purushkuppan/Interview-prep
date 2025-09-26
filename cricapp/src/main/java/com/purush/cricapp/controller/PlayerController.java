package com.purush.cricapp.controller;

import com.purush.cricapp.model.PlayerRequest;
import com.purush.cricapp.model.PlayerResponse;
import com.purush.cricapp.service.PlayerService;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/player")
@Log4j2
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @PostMapping
    public ResponseEntity<PlayerResponse> addPlayer(@Valid  @RequestBody PlayerRequest playerRequest){

        log.info("Adding player request {}", playerRequest);

        PlayerResponse playerResponse = playerService.addPlayer(playerRequest);

        return new ResponseEntity<>(playerResponse, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<PlayerResponse>> getPlayers(){
        log.info("Get players request");

        List<PlayerResponse> playerResponses = playerService.getPlayers();

        return new ResponseEntity<>(playerResponses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerResponse> findByPlayerId(@PathVariable("id") Integer playerId){
       log.info("Finding player by id {}", playerId);

        PlayerResponse playerResponses = playerService.findByPlayerId(playerId);

        return new ResponseEntity<>(playerResponses, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteByPlayerId(@PathVariable("id") Integer playerId){
        log.info("Delete player by id {}", playerId);

        String playerResponses = playerService.deleteById(playerId);

        return new ResponseEntity<>(playerResponses, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerResponse>> searchPlayers(@RequestParam("role")  String role){
        log.info("Searching player by role {}", role);

        List<PlayerResponse> playerResponses = playerService.searchPlayers(role);

        return new ResponseEntity<>(playerResponses, HttpStatus.OK);
    }
}
