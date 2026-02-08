package com.airtribe.learntrack.entity;

public class Trainer extends Person {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Trainer(String id, String firstName, String lastName, String email, int age){
        super(id, firstName, lastName, email);
        setAge(age);
    }

    @Override
    public String getDisplayName() {
        return "Trn" + super.getDisplayName();
    }
}
