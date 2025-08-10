package com.gestaocursos1.gestaodecursosapplication.modules.users.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ExceptionHander{
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object>tratarexceção(MethodArgumentNotValidException e){
       return new ResponseEntity("Campos obrigatórios não foram preenchidos" , HttpStatus.BAD_REQUEST);
    }
}
