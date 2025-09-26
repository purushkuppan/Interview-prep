package com.purush.cricapp.repository;

import com.purush.cricapp.entity.PlayerMongoEntity;
import org.springframework.context.annotation.Profile;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("mongo")
public interface PlayerMongoRepository extends MongoRepository<PlayerMongoEntity, Integer> {
    List<PlayerMongoEntity> findByRole(String role);
}
