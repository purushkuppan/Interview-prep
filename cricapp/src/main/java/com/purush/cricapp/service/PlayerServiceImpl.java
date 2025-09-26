package com.purush.cricapp.service;

import com.purush.cricapp.entity.PlayerEntity;
import com.purush.cricapp.exception.CricketAppServiceRutimeException;
import com.purush.cricapp.model.PlayerRequest;
import com.purush.cricapp.model.PlayerResponse;
import com.purush.cricapp.repository.PlayerRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
@Profile("mysql")
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Override
    public PlayerResponse addPlayer(PlayerRequest playerRequest) {

        log.info("Inside add player method");

        PlayerEntity PlayerEntity = new PlayerEntity();

        BeanUtils.copyProperties(playerRequest, PlayerEntity);

        playerRepository.save(PlayerEntity);

        PlayerResponse playerResponse = new PlayerResponse();

        BeanUtils.copyProperties(PlayerEntity, playerResponse);
        log.info("finished processing add player method {}",  playerResponse);

        return playerResponse;
    }

    @Override
    public List<PlayerResponse> getPlayers() {
        log.info("Inside get players method");

        List<PlayerEntity>  playerEntities = playerRepository.findAll();

        List<PlayerResponse> playerResponses = playerEntities.stream()
                .map(PlayerEntity -> {
                    PlayerResponse playerResponse = new PlayerResponse();
                    BeanUtils.copyProperties(PlayerEntity, playerResponse);
                    return playerResponse;
                }).toList();

        return playerResponses;
    }

    @Override
    public PlayerResponse findByPlayerId(final Integer playerId) {
        PlayerEntity  playerEntities = playerRepository.findById(playerId)
                .orElseThrow(()-> new CricketAppServiceRutimeException("player not found with given Id", "PLAYER_NOT_FOUND"));

        PlayerResponse playerResponse = new PlayerResponse();
        BeanUtils.copyProperties(playerEntities, playerResponse);

        return playerResponse;
    }

    @Override
    public String deleteById(Integer playerId) {
        playerRepository.deleteById(playerId);

        return "delete player by id " + playerId + " successfully";
    }

    @Override
    public List<PlayerResponse> searchPlayers(String role) {
        List<PlayerEntity> playerEntities = playerRepository.findByRole(role);
        List<PlayerResponse> playerResponses = playerEntities.stream()
                .map(PlayerEntity -> {
                    PlayerResponse playerResponse = new PlayerResponse();
                    BeanUtils.copyProperties(PlayerEntity, playerResponse);
                    return playerResponse;
                }).toList();
        return playerResponses;
    }
}
