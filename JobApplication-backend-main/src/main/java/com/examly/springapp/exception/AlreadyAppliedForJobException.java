package com.examly.springapp.exception;

public class AlreadyAppliedForJobException extends RuntimeException { 
    public AlreadyAppliedForJobException(String msg) { 
        super(msg); 
    }
 }

