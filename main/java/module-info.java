module org.example.examen3_bhm {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.examen3_bhm to javafx.fxml;
    exports org.example.examen3_bhm;
    exports Modelo;
    exports Controlador;
    exports Vista;
}