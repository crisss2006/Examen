module org.duoc.examen {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.duoc.examen to javafx.fxml;
    opens org.duoc.examen.model to javafx.base;

    exports org.duoc.examen;
    exports org.duoc.examen.model;
}