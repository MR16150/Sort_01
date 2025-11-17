package com.example.sort01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {


    private static Stage pStage;

    @Override
    public void start(Stage pStage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("gui.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        pStage.setTitle("Sort!");
        pStage.setScene(scene);
        pStage.show();
    }
    public static Stage getPrimaryStage() {
        return pStage;
    }
    public static void main(String[] args) {
        launch();
    }

}