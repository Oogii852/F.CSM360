package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        // Програм эхлэхдээ primary.fxml файлыг уншиж, 640x480 хэмжээтэй цонх үүсгэнэ
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setTitle("RGB7011 - Минут секунд"); // Цонхны гарчиг
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        // resources/com/example/ хавтсан доторх fxml файлыг ачааллах
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(); // Програмыг ажиллуулах үндсэн функц
    }
}