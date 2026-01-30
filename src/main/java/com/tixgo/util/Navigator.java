package com.tixgo.util;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigator {
    // Pastikan parameter di sini (Stage, String, String) sesuai dengan yang dipanggil Controller
    public static void navigate(Stage stage, String fxmlName, String title) {
        try {
            // Kita arahkan otomatis ke folder /fxml/ di resources
            FXMLLoader loader = new FXMLLoader(Navigator.class.getResource("/fxml/" + fxmlName));
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            
            // Opsional: Tambahkan CSS global jika ada
            if (Navigator.class.getResource("/css/style.css") != null) {
                scene.getStylesheets().add(Navigator.class.getResource("/css/style.css").toExternalForm());
            }

            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.err.println("Gagal navigasi ke: " + fxmlName);
            e.printStackTrace();
        }
    }
}