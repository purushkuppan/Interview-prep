package com.purush.cricapp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CricErrorResponse {
    private String errorMessage;
    private String errorCode;
}
