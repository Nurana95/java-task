package com.example.demo.exception.TaskEx;

public class TaskNotFoundException extends  RuntimeException{
    public TaskNotFoundException(String message){
        super(message);
    }
}
