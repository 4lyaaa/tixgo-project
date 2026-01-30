package com.tixgo.controller;

import com.tixgo.util.Navigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class LandingController {

    @FXML
    public void handleGoToLogin(ActionEvent event) {
        // Mengambil stage saat ini
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        
        // Pindah ke halaman Login.fxml (Pastikan filenya sudah dibuat nanti)
        Navigator.navigate(stage, "Login.fxml", "Login - TixGo");
    }
}