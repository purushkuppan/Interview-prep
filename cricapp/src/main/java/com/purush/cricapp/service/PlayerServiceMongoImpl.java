package com.purush.cricapp.service;

import com.purush.cricapp.entity.PlayerMongoEntity;
import com.purush.cricapp.exception.CricketAppServiceRutimeException;
import com.purush.cricapp.model.PlayerRequest;
import com.purush.cricapp.model.PlayerResponse;
import com.purush.cricapp.repository.PlayerMongoRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
@Profile("mongo")
public class PlayerServiceMongoImpl implements PlayerService {

    @Autowired
    private PlayerMongoRepository playerMongoRepository;

    @Override
    public PlayerResponse addPlayer(PlayerRequest playerRequest) {

        log.info("Inside add player method");

        PlayerMongoEntity PlayerMongoEntity = new PlayerMongoEntity();

        BeanUtils.copyProperties(playerRequest, PlayerMongoEntity);

        playerMongoRepository.save(PlayerMongoEntity);

        PlayerResponse playerResponse = new PlayerResponse();

        BeanUtils.copyProperties(PlayerMongoEntity, playerResponse);
        log.info("finished processing add player method {}",  playerResponse);

        return playerResponse;
    }

    @Override
    public List<PlayerResponse> getPlayers() {
        log.info("Inside get players method");

        List<PlayerMongoEntity>  playerEntities = playerMongoRepository.findAll();

        List<PlayerResponse> playerResponses = playerEntities.stream()
                .map(PlayerMongoEntity -> {
                    PlayerResponse playerResponse = new PlayerResponse();
                    BeanUtils.copyProperties(PlayerMongoEntity, playerResponse);
                    return playerResponse;
                }).toList();

        return playerResponses;
    }

    @Override
    public PlayerResponse findByPlayerId(final Integer playerId) {
        PlayerMongoEntity  playerEntities = playerMongoRepository.findById(playerId)
                .orElseThrow(()-> new CricketAppServiceRutimeException("player not found with given Id", "PLAYER_NOT_FOUND"));

        PlayerResponse playerResponse = new PlayerResponse();
        BeanUtils.copyProperties(playerEntities, playerResponse);

        return playerResponse;
    }

    @Override
    public String deleteById(Integer playerId) {
        playerMongoRepository.deleteById(playerId);

        return "delete player by id " + playerId + " successfully";
    }

    @Override
    public List<PlayerResponse> searchPlayers(String role) {
        List<PlayerMongoEntity> playerEntities = playerMongoRepository.findByRole(role);
        List<PlayerResponse> playerResponses = playerEntities.stream()
                .map(PlayerMongoEntity -> {
                    PlayerResponse playerResponse = new PlayerResponse();
                    BeanUtils.copyProperties(PlayerMongoEntity, playerResponse);
                    return playerResponse;
                }).toList();
        return playerResponses;
    }
}
