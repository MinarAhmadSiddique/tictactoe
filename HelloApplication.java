package com.example.toctac;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        TicTacToe Tic =new TicTacToe();
        Scene scene = new Scene(Tic.getRoot(),400, 300 );
        stage.setTitle("TocTacToe");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}