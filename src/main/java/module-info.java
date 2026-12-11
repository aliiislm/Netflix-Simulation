module com.example.netflixsimulation {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.media;
    requires java.desktop;


    opens com.example.netflixsimulation to javafx.fxml;
    exports com.example.netflixsimulation;
}