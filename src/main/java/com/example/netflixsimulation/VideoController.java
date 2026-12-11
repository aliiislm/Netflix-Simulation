package com.example.netflixsimulation;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class VideoController implements Initializable {

    private boolean isPlayed = false;
    MediaPlayer mediaPlayer;

    private static String videoPath;

    public static void setVideoPath(String path) {
        videoPath = path;
    }


    @FXML
    private TextField commentTextField;

    @FXML
    private MediaView mediaView;

    @FXML
    private Button sendCommentButton;

    @FXML
    private ListView<String> showComment;

    @FXML
    private Button playButton;

    @FXML
    private Slider volumeSlider;

    @FXML
    private Slider videoSlider;

    @FXML
    private Label timeLabel;

    @FXML
    private Button exitButton;

    @FXML
    void backToHome(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Home.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void playOrPause(MouseEvent event) {
        if (!isPlayed) {
            mediaPlayer.play();
            isPlayed = true;
            playButton.setText("Pause");
        } else {
            mediaPlayer.pause();
            isPlayed = false;
            playButton.setText("Play");
        }
    }

//    public void playVideo(String resourcePath) {
//        String path = new File("src/main/resources/Movies/F1.mp4").toURI().toString();
//        Media media = new Media(path);
//        MediaPlayer mediaPlayer = new MediaPlayer(media);
//        mediaView.setMediaPlayer(mediaPlayer);
//        this.mediaPlayer = mediaPlayer;
//        playButton.setText("Play");
//    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (videoPath == null) {
            showAlert("Video is Not Available");
        } else {

            String path = new File(videoPath).toURI().toString();
            Media media = new Media(path);
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);
            this.mediaPlayer = mediaPlayer;
            playButton.setText("Play");
            volumeSlider.valueProperty().addListener(observable -> {
                mediaPlayer.setVolume(100.0);
            });
            mediaPlayer.setVolume(volumeSlider.getValue() / 100.0);

            videoSlider.setOnMouseReleased(e -> {
                mediaPlayer.seek(Duration.seconds(videoSlider.getValue()));
            });

            mediaPlayer.setOnReady(() -> {
                double totalSeconds = media.getDuration().toSeconds();
                videoSlider.setMax(totalSeconds);
                if (timeLabel != null) {
                    timeLabel.setText("/00" + (int) media.getDuration().toSeconds());
                }
            });

            mediaPlayer.currentTimeProperty().addListener((observableValue, oldValue, newValue) -> {
                videoSlider.setValue(newValue.toSeconds());
                if (timeLabel != null) {
                    String current = formatTime(newValue);
                    String total = formatTime(mediaPlayer.getMedia().getDuration());
                    timeLabel.setText(current + "/" + total);
                }
            });

        }
    }

    @FXML
    void addComment(MouseEvent event) {
        if (commentTextField.getText() == null) {
            showAlert("Comment Field is Empty!");
        } else {
            StringBuilder comment = new StringBuilder();
            comment.append("Username: " + Database.getInstance().getCurrentUser().getUsername() + "   Comment:" + commentTextField.getText());
            showComment.getItems().add(comment.toString());
            commentTextField.setText("");
        }
    }

    private void showAlert(String errorMessage) {
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error!");
        error.setContentText(errorMessage);
        error.showAndWait();
    }

    private String formatTime(Duration duration) {
        int seconds = (int) duration.toSeconds();
        return String.format("%02d", seconds);
    }
}
