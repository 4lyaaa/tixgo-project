package com.tixgo.controller;

import com.tixgo.util.Navigator;
import com.tixgo.util.AlertUtil;
import com.tixgo.context.AppContext;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    public void handleBack(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Navigator.navigate(stage, "LandingPage.fxml", "TixGo - Home");
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        // Validasi input sederhana sebelum ke Database
        if (username.isEmpty() || password.isEmpty()) {
            AlertUtil.showError("Peringatan", "Username dan Password tidak boleh kosong!");
            return;
        }

        try {
            // Tugas Poin 1 & 2: Menggunakan DataSource dari AppContext
            Connection conn = AppContext.getInstance().getConnection();
            String sql = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Tugas Poin 3: Simpan Session State (Siapa yang sedang login)
                AppContext.getInstance().setSession(username, rs.getString("role"));
                
                System.out.println("Login Berhasil! Role: " + rs.getString("role"));

                // Tugas Poin 3: Navigasi ke Dashboard setelah login sukses
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Navigator.navigate(stage, "Dashboard.fxml", "TixGo - Dashboard");
            } else {
                // Tugas Poin 4: Menampilkan Error Dialog yang konsisten
                AlertUtil.showError("Login Gagal", "Username atau password salah!");
            }
        } catch (SQLException e) {
            // Tugas Poin 4: Error handling & Logging
            e.printStackTrace();
            AlertUtil.showError("Database Error", "Gagal menghubungi server database: " + e.getMessage());
        }
    }
}