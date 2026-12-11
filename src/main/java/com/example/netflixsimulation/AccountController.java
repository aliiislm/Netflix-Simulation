package com.example.netflixsimulation;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class AccountController {

    @FXML
    private Button accountButton;

    @FXML
    private Button homeButton;

    @FXML
    private Label birthday;

    @FXML
    private Label password;

    @FXML
    private Label username;

    @FXML
    void goToAccountPage(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Account.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void goToHome(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void signOut(MouseEvent event) throws IOException {
        Database.getUsers().remove(Database.getInstance().getCurrentUser());
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    public void setLabel(MouseEvent event){
        username.setText(Database.getInstance().getCurrentUser().getUsername());
        password.setText(Database.getInstance().getCurrentUser().getPassword());
        birthday.setText(Database.getInstance().getCurrentUser().getBirthDate().getValue().format(DateTimeFormatter.ofPattern("YYYY/MM/DD")));
    }
}
