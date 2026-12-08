module ec.edu.epn.primerainterfazjfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;
    requires mysql.connector.j;

    opens ec.edu.epn.primerainterfazjfx to javafx.fxml;
    opens ec.edu.epn.primerainterfazjfx.controlador to javafx.fxml;
    exports ec.edu.epn.primerainterfazjfx;
}

