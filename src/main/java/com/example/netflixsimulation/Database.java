package com.example.netflixsimulation;

import java.util.ArrayList;

public class Database {

    private static ArrayList<User> users = new ArrayList<User>();

    private  static  Database instance;

    private  User currentUser;

    private Database(){};

    public static Database getInstance(){
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }
    public User getCurrentUser(){
        return this.currentUser;
    }
    public void setCurrentUser(User currentUser){
        this.currentUser = currentUser;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }
}
