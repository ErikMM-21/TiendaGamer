module gameclass.tiendagamer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;

    opens gameclass.tiendagamer to javafx.fxml;
    opens gameclass.tiendagamer.Controllers to javafx.fxml;
    opens gameclass.tiendagamer.Modelo to javafx.base;
    exports gameclass.tiendagamer.Controllers;
    exports gameclass.tiendagamer;
}
