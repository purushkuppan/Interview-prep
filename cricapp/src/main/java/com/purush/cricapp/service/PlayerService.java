package com.purush.cricapp.service;

import com.purush.cricapp.model.PlayerRequest;
import com.purush.cricapp.model.PlayerResponse;

import java.util.List;

public interface PlayerService {
    PlayerResponse addPlayer(PlayerRequest playerRequest);

    List<PlayerResponse> getPlayers();

    PlayerResponse findByPlayerId(Integer playerId);

    String deleteById(Integer playerId);

    List<PlayerResponse> searchPlayers(String role);
}
