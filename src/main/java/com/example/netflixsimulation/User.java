package com.example.netflixsimulation;
import javafx.scene.control.DatePicker;

import java.util.Calendar;

public class User {
    private String username;
    private String password;
    private DatePicker birthDate;
    private String phoneNumber;

    public User(String username, String password, DatePicker birthDate, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.birthDate = birthDate;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public DatePicker getBirthDate() {
        return birthDate;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
