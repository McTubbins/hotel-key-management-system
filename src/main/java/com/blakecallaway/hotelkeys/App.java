package com.blakecallaway.hotelkeys;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new Label("Hotel Key Management"), 800, 500));
        stage.setTitle("Hotel Key Management");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}