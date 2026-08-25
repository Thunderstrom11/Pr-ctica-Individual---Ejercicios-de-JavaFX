module ni.edu.ni.sesion3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.ni.sesion3 to javafx.fxml;
    exports ni.edu.ni.sesion3;
}