module gameclass.tiendagamer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens gameclass.tiendagamer to javafx.fxml;
    exports gameclass.tiendagamer;
}
