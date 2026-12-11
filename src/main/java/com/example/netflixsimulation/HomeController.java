package com.example.netflixsimulation;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.io.IOException;


public class HomeController {


    @FXML
    private AnchorPane Anchor2;

    @FXML
    private ScrollPane ScrollPane;

    @FXML
    private Button accountButton;

    @FXML
    private Button exitButton;

    @FXML
    private GridPane gridPane;

    @FXML
    private Button homeButton;

    @FXML
    private ImageView imgv1;

    @FXML
    private ImageView imgv2;

    @FXML
    private ImageView imgv3;

    @FXML
    private ImageView imgv4;

    @FXML
    private ImageView imgv5;

    @FXML
    private ImageView imgv6;

    @FXML
    private ImageView imgv7;

    @FXML
    private ImageView imgv8;

    @FXML
    private ImageView imgv9;


    @FXML
    private VBox sideBarVbox;

    @FXML
    private VBox vbox1;

    @FXML
    private VBox vbox2;

    @FXML
    private VBox vbox3;

    @FXML
    private VBox vbox4;

    @FXML
    private VBox vbox5;

    @FXML
    private VBox vbox6;

    @FXML
    private VBox vbox7;

    @FXML
    private VBox vbox8;

    @FXML
    private VBox vbox9;

    @FXML
    void accountPage(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Account.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void display1(MouseEvent event) throws IOException {
        VideoController.setVideoPath("src/main/resources/Movies/Fury.mp4");
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void display2(MouseEvent event) throws IOException {
//        VideoController.setVideoPath("src/main/resources/Movies/Ghosted.mp4");
//        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
//        Scene scene = new Scene(fxmlLoader.load());
//        Main.setScene(scene);
    }

    @FXML
    void display3(MouseEvent event) throws IOException {
        VideoController.setVideoPath("src/main/resources/Movies/John Wick.mp4");
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void display4(MouseEvent event) throws IOException {
//        VideoController.setVideoPath("src/main/resources/Movies/Red Notice.mp4");
//        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
//        Scene scene = new Scene(fxmlLoader.load());
//        Main.setScene(scene);
    }

    @FXML
    void display5(MouseEvent event) throws IOException {
//        VideoController.setVideoPath("src/main/resources/Movies/Road House.mp4");
//        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
//        Scene scene = new Scene(fxmlLoader.load());
//        Main.setScene(scene);
    }

    @FXML
    void display6(MouseEvent event) throws IOException {
        VideoController.setVideoPath("src/main/resources/Movies/Spiderman.mp4");
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void display7(MouseEvent event) throws IOException {
        VideoController.setVideoPath("src/main/resources/Movies/F1.mp4");
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }


    @FXML
    void display8(MouseEvent event) throws IOException {
//        VideoController.setVideoPath("src/main/resources/Movies/Redeeming Love.mp4");
//        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("VideoPlayer.fxml"));
//        Scene scene = new Scene(fxmlLoader.load());
//        Main.setScene(scene);
    }


    @FXML
    void exitApp(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void home(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
