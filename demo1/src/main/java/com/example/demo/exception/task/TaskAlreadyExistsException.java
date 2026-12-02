package com.example.demo.exception.task;

public class TaskAlreadyExistsException extends RuntimeException {
public TaskAlreadyExistsException (String message){
    super(message);
}
}
