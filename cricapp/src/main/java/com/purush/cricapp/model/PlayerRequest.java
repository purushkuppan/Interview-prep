package com.purush.cricapp.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlayerRequest {

    @NotNull
    @NotEmpty
    private String playerName;

    @NotNull
    @NotEmpty
    private String role;
}
