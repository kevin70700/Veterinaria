module co.edu.uniquindio.poo.veterinaria1 {
    requires javafx.controls;
    requires javafx.fxml;

    // Paquetes que contienen FXML y sus controladores
    opens co.edu.uniquindio.poo.veterinaria1.view to javafx.fxml;
    opens co.edu.uniquindio.poo.veterinaria1.viewcontroller to javafx.fxml;

    // Exporta lo que necesite ser visible
    exports co.edu.uniquindio.poo.veterinaria1.app;
    exports co.edu.uniquindio.poo.veterinaria1.model;
    exports co.edu.uniquindio.poo.veterinaria1.Controller;
}