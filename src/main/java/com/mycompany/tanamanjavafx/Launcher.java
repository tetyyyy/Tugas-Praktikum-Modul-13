package com.mycompany.tanamanjavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Launcher extends Application {
    private static Stage stageUtama;

    @Override
    public void start(Stage primaryStage) throws Exception {
        stageUtama = primaryStage;
        pindahKeLogin();
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(450);
        primaryStage.centerOnScreen();
        primaryStage.show();
    }

    public static void pindahKeLogin() throws Exception {
        Parent root = FXMLLoader.load(Launcher.class.getResource("login.fxml"));
        stageUtama.setTitle("TanamanJavaFX - Login");
        stageUtama.setScene(new Scene(root, 600, 450));
        stageUtama.setResizable(false);
    }

    public static void pindahKeDashboard() throws Exception {
        Parent root = FXMLLoader.load(Launcher.class.getResource("dashboard.fxml"));
        stageUtama.setTitle("TanamanJavaFX - Dashboard");
        stageUtama.setScene(new Scene(root, 800, 550));
        stageUtama.setResizable(true);
        stageUtama.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}