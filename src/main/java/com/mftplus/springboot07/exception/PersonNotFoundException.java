package com.mftplus.springboot07.exception;

public class PersonNotFoundException extends RuntimeException{

    public PersonNotFoundException(String message) {
        super(message);
    }

    public PersonNotFoundException(Long id){
        super("person with id"+ id + " not found");
    }
}
