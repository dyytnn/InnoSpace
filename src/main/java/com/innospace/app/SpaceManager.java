package com.innospace.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SpaceManager extends Application {
    private static SpaceManager instance;

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void setPrimaryStage(Stage primaryStage) {
        SpaceManager.primaryStage = primaryStage;
    }

    public static SpaceManager getInstance() {
        if (instance == null) {
            instance = new SpaceManager();
        }
        return instance;
    }
    private static Stage primaryStage;

    @Override
    public void start(Stage primaryStage) throws IOException {
        SpaceManagerController.getInstance().setID("BM1");
        SpaceManager.primaryStage = primaryStage;
        openSpaceManagerView();
    }

    public static void openSpaceManagerView() {
        try {
            if (primaryStage == null) primaryStage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(
            SpaceManager.class.getResource("SpaceManager-view-Page0.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1024, 720);
            primaryStage.setTitle("INNOSpace - Quản lý");
            primaryStage.setScene(scene);
            primaryStage.setOnCloseRequest(event -> {
                System.out.println("Application is closing...");
                primaryStage.close();
            });
            primaryStage.show();
        } catch (IOException e) {
            System.out.println("Error loading SpaceManager view: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
