module com.tixgo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    
    // Coba salah satu saja dari bawah ini, jangan keduanya:
    requires java.mail; //requires java.mail

    opens com.tixgo.controller to javafx.fxml;
    exports com.tixgo;
}