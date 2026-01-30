package com.tixgo.context;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AppContext {
    private static AppContext instance;
    private Connection connection;
    private String currentUser;
    private String userRole;

    // Singleton pattern
    private AppContext() {}

    public static AppContext getInstance() {
        if (instance == null) {
            instance = new AppContext();
        }
        return instance;
    }

    /**
     * Mengambil koneksi database. 
     * Jika koneksi belum ada atau sudah tertutup, akan dibuatkan yang baru.
     */
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Konfigurasi Database - Sesuaikan password Anda
                String url = "jdbc:postgresql://localhost:5432/tixgo_db";
                String user = "postgres";
                String pass = "admin123"; //sesuaikan dengan password SQL Shell
                
                this.connection = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi Database Berhasil!");
            } catch (SQLException e) {
                System.err.println("Koneksi Database Gagal: " + e.getMessage());
                throw e; // Dilempar agar bisa ditangkap oleh AlertUtil di Controller
            }
        }
        return connection;
    }

    /**
     * Session Management (Tugas Poin 3: SessionContext)
     * Digunakan untuk menyimpan data user yang sedang login di seluruh aplikasi.
     */
    public void setSession(String username, String role) {
        this.currentUser = username;
        this.userRole = role;
    }

    public String getCurrentUser() { return currentUser; }
    public String getUserRole() { return userRole; }
    
    // Untuk membersihkan sesi saat logout
    public void clearSession() {
        this.currentUser = null;
        this.userRole = null;
    }
}