package com.purush.cricapp.exception;

import com.purush.cricapp.model.CricErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CricketAppServiceRutimeException.class)
    public ResponseEntity<CricErrorResponse> handleCricketAppServiceRutimeException(CricketAppServiceRutimeException cricketAppServiceRutimeException) {

        CricErrorResponse cricErrorResponse = CricErrorResponse.builder()
                .errorCode(cricketAppServiceRutimeException.getErrorCode())
                .errorMessage(cricketAppServiceRutimeException.getMessage())
                .build();

        return new ResponseEntity<>(cricErrorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
