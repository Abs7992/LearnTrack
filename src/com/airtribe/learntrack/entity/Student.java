package com.airtribe.learntrack.entity;

public class Student extends Person{
    private String batch;
    private Boolean status;

    public Student(String id, String firstName, String lastName, String batch, Boolean active) {
        super(id,firstName,lastName);
        setBatch(batch);
        setStatus(active);
    }

    public Student(String id, String firstName, String lastName, String email, String batch, Boolean active) {
        super(id,firstName,lastName,email);
        setBatch(batch);
        setStatus(active);
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    @Override
    public String getDisplayName() {
        return "Std:" + super.getDisplayName();
    }
}
