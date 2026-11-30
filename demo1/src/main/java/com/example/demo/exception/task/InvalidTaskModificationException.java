package com.example.demo.exception.TaskEx;

public class InvalidTaskModificationException extends  RuntimeException{
public InvalidTaskModificationException(String message){
    super(message);
}
}
