package com.example.demo.exception.task;

public class TaskAlreadyDeletedException extends RuntimeException {
public TaskAlreadyDeletedException(String message){
    super(message);
}
}
