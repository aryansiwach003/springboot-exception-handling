package com.aryan.DemorestController.entity;

public class StudentNotFoundException extends RuntimeException{
      public StudentNotFoundException(String message){
            super(message);
      }
}
