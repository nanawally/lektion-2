package com.nanawally.javaee.lektion_2;

// Prep for @TestConfig class
public class Student {

    private String username;

    public Student(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
