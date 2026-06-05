module com.example.clinicmangement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.clinicmangement to javafx.fxml;
    exports com.example.clinicmangement;
}