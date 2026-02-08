package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.exception.InvalidInputException;

public class Person {
    private String id;
    private String firstName;
    private String lastName;
    private String email;

    public Person(String id, String firstName, String lastName) {
        setId(id);
        setFirstName(firstName);
        setLastName(lastName);
    }

    public Person(String id, String firstName, String lastName, String email) {
        setId(id);
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
    }

    public String getDisplayName(){
            return firstName + lastName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null) {
            throw new InvalidInputException("Student ID cannot be null");
        }
        if(id.trim().isEmpty()) {
            throw new InvalidInputException("Student ID cannot be empty");
        }

        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null) {
            throw new InvalidInputException("First name cannot be null");
        }

        if (firstName.trim().isEmpty()) {
            throw new InvalidInputException("First name cannot be empty");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null) {
            throw new InvalidInputException("Last name cannot be null");
        }

        if (lastName.trim().isEmpty()) {
            throw new InvalidInputException("Last name cannot be empty");
        }
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email == null) {
            throw new InvalidInputException("Student email cannot be null");
        }
        if(email.trim().isEmpty()) {
            throw new InvalidInputException("Student email cannot be empty");
        }
        if(!email.contains("@")) {
            throw new InvalidInputException("Not a valid Email Address");
        }
        this.email = email;
    }

}
