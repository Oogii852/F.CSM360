package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtInput;

    @FXML
    private Label txtMInutSecond;

    @FXML
    void onbuttonclick(ActionEvent event) {

        String input = txtInput.getText().trim();

        if (input.isEmpty() || !input.matches("\\d+")) {
            txtMInutSecond.setText("Зөвхөн эерэг тоо оруулна уу!");
            return;
        }

        try {
            int totalSeconds = Integer.parseInt(input);

            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            txtMInutSecond.setText("Минут секунд : " + minutes + " " + seconds);

        } catch (NumberFormatException e) {
            txtMInutSecond.setText("Хэтэрхий том тоо байна!");
        }
    }
}