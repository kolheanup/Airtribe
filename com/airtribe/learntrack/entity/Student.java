package com.airtribe.learntrack.entity;
import com.airtribe.learntrack.util.IdGenerator;


public class Student extends Person {
    // 🔒 Private fields
    private String batch;
    private boolean active;

      // Constructor with all fields (ID auto-generated)
    public Student(String firstName, String lastName, String email, String batch) {
        super(IdGenerator.generateStudentId(), firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }


       // Overloaded constructor (without email, still auto-generates ID)
    public Student(String firstName, String lastName, String batch) {
        super(IdGenerator.generateStudentId(), firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }


    // 📖 Getters & Setters
    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public void deactivate() { this.active = false; }

    // 🔄 Polymorphism: override toString()
    @Override
    public String toString() {
        return "Student [id=" + getId() + ", name=" + getFirstName() + " " + getLastName() +
               ", email=" + getEmail() + ", batch=" + batch + ", active=" + active + "]";
    }
}