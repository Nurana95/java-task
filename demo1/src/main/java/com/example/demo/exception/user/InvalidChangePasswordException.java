package com.example.demo.exception.user;


public class InvalidChangePasswordException extends RuntimeException {
    public InvalidChangePasswordException(String message) {
        super(message);
    }
}