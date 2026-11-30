package com.mycompany.tanamanjavafx;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML private TextField fieldUser;
    @FXML private PasswordField fieldPass;

    @FXML
    private void handleMasuk() {
        String user = fieldUser.getText();
        String pass = fieldPass.getText();

        if (user.equals("admin") && pass.equals("123")) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("dashboard.fxml"));
                Stage stage = (Stage) fieldUser.getScene().getWindow();
                stage.setScene(new Scene(root, 600, 400));
                stage.setTitle("Dashboard Tanaman");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Gagal");
            alert.setHeaderText(null);
            alert.setContentText("Username atau Password salah!");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleKeluar() {
        Stage stage = (Stage) fieldUser.getScene().getWindow();
        stage.close();
    }
}