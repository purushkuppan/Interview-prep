package com.purush.cricapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.lang.annotation.Documented;

@Data
@Document(collation = "player")
public class PlayerMongoEntity {

    @Id
    private Integer playerId;

    private String playerName;

    private String role;
}
