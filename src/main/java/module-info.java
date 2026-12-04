/*module gameclass.tiendagamer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;
    requires java.desktop;
    

    opens gameclass.tiendagamer to javafx.fxml;
    opens gameclass.tiendagamer.Controllers to javafx.fxml;
    opens gameclass.tiendagamer.Modelo to javafx.base;
    exports gameclass.tiendagamer.Controllers;
    exports gameclass.tiendagamer;
    
}
*/
module gameclass.tiendagamer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;
    requires com.github.librepdf.openpdf;

    opens gameclass.tiendagamer to javafx.fxml;
    opens gameclass.tiendagamer.Controllers to javafx.fxml;
    opens gameclass.tiendagamer.Modelo to javafx.base;

    exports gameclass.tiendagamer;
    exports gameclass.tiendagamer.Controllers;
    exports gameclass.tiendagamer.Modelo;
    exports gameclass.tiendagamer.Util;
}
