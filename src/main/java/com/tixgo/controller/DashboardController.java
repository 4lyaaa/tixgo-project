package com.tixgo.controller;

import com.tixgo.context.AppContext;
import com.tixgo.util.Navigator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private void handleLogout(ActionEvent event) {
        // 1. Tugas Poin 3: Hapus Session State agar aman
        AppContext.getInstance().clearSession();
        
        System.out.println("User telah logout.");

        // 2. Navigasi kembali ke Landing Page
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Navigator.navigate(stage, "LandingPage.fxml", "TixGo - Home");
    }
}