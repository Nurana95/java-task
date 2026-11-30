package com.example.demo.exception.UserEx;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) { super(message); }
}