package com.example.demo.exception.user;

public class UserAlreadyActivatedException extends RuntimeException {
    public UserAlreadyActivatedException(String message)
    { super(message); }
}