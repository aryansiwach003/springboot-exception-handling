package com.aryan.DemorestController.entity;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {


    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handelException(StudentNotFoundException exc){
        StudentErrorResponse error=new StudentErrorResponse();

        error.setMessage(exc.getMessage());
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setTime(System.currentTimeMillis());

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handelException(Exception exc){
        StudentErrorResponse error=new StudentErrorResponse();

        error.setMessage("oops... feels like you have hit the bad request!");
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setTime(System.currentTimeMillis());

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
}
