package com.interview.bbl_tech_interview_0226.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long id) {
        super("User not found with Id: " + id);
    }
}
