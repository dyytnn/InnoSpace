module com.innospace.app {
    requires javafx.fxml;
    requires javafx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;
    requires java.desktop;
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;
    requires layout;
    requires kernel;
    requires io;

    opens com.innospace.app to javafx.fxml;
    opens DTO to javafx.base;

    exports com.innospace.app;
}
