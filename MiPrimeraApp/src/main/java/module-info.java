module com.ejemplo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    opens com.ejemplo to javafx.fxml;
    opens com.ejemplo.Controllers to javafx.fxml;
    opens com.ejemplo.Models to javafx.base;
    exports com.ejemplo;
}
