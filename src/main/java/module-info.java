module org.example.tema3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires javafx.graphics;

    requires java.sql;
    requires org.postgresql.jdbc;
    requires java.desktop;

    opens org.example.tema3 to javafx.fxml;
    exports org.example.tema3;

    opens org.example.tema3.model to java.sql;
    exports org.example.tema3.model;

    exports org.example.tema3.presentation;
    opens org.example.tema3.presentation to javafx.fxml;

    exports org.example.tema3.dataaccess;
    opens org.example.tema3.dataaccess to java.sql;

    exports org.example.tema3.connection;
    opens org.example.tema3.connection to java.sql;
}