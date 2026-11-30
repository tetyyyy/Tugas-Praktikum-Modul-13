package com.mycompany.tanamanjavafx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML private TextField fieldNama;
    @FXML private TextField fieldJenis;
    @FXML private TextField fieldUmur;
    @FXML private TextField fieldKondisi;
    @FXML private TableView<Tanaman> tabelTanaman;
    @FXML private TableColumn<Tanaman, String> kolomNama;
    @FXML private TableColumn<Tanaman, String> kolomJenis;
    @FXML private TableColumn<Tanaman, Integer> kolomUmur;
    @FXML private TableColumn<Tanaman, String> kolomKondisi;

    private ObservableList<Tanaman> daftar = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        kolomNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        kolomJenis.setCellValueFactory(new PropertyValueFactory<>("jenis"));
        kolomUmur.setCellValueFactory(new PropertyValueFactory<>("umur"));
        kolomKondisi.setCellValueFactory(new PropertyValueFactory<>("kondisi"));

        daftar.add(new Tanaman("Monstera", "Hias", 30, "Sehat"));
        daftar.add(new Tanaman("Lidah Mertua", "Hias", 45, "Sehat"));
        tabelTanaman.setItems(daftar);
    }

    @FXML
    private void handleTambah() {
        try {
            String nama = fieldNama.getText();
            String jenis = fieldJenis.getText();
            int umur = Integer.parseInt(fieldUmur.getText());
            String kondisi = fieldKondisi.getText();

            if (nama.isEmpty() || jenis.isEmpty()) {
                throw new DataTidakValidException("Nama dan Jenis tidak boleh kosong!");
            }

            daftar.add(new Tanaman(nama, jenis, umur, kondisi));
            fieldNama.clear(); fieldJenis.clear(); fieldUmur.clear(); fieldKondisi.clear();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Umur harus angka!");
            alert.showAndWait();
        } catch (DataTidakValidException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleHapus() {
        Tanaman pilih = tabelTanaman.getSelectionModel().getSelectedItem();
        if (pilih != null) {
            daftar.remove(pilih);
        }
    }

    @FXML
    private void handleLogout() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
            Stage stage = (Stage) fieldNama.getScene().getWindow();
            stage.setScene(new Scene(root, 600, 400));
            stage.setTitle("Login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}