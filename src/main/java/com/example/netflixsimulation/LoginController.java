package com.example.netflixsimulation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {

    @FXML
    private AnchorPane MainPane;


    @FXML
    private DatePicker BirthDateTextField;

    @FXML
    private Tab LoginTab;

    @FXML
    private Button SignUpButton;

    @FXML
    private Tab SignUpTab;

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordLogin;

    @FXML
    private PasswordField signUpPassword;

    @FXML
    private TextField phoneNumberTextField;

    @FXML
    private TextField userNameLogin;

    @FXML
    private TextField usernameTextField;

    private void showAlert(String errorMessage){
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error!");
        error.setContentText(errorMessage);
        error.showAndWait();
    }


    @FXML
    void Login(ActionEvent event) throws IOException {
        boolean find = false;
        for(User usr: Database.getUsers()){
            if(usr.getUsername().equals(userNameLogin.getText())){
                if(usr.getPassword().equals(passwordLogin.getText())){
                    find = true;
                    break;
                }
            }
        }
        if(find){
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Main.setScene(scene);
        }
        else {
            showAlert("Account Not Found!\nYou Need To Sign Up First.");
        }
    }

    @FXML
    void SignUp(ActionEvent event) throws IOException {
        String username = usernameTextField.getText();
        String password = signUpPassword.getText();
        String phoneNumber = phoneNumberTextField.getText();
        DatePicker birthDate = BirthDateTextField;
        User user = new User(username, password, birthDate, phoneNumber);
        Database.getInstance().setCurrentUser(user);
        Database.getUsers().add(user);

        usernameTextField.setText("");
        signUpPassword.setText("");
        phoneNumberTextField.setText("");

    }

}
