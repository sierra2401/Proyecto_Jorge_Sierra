module org.example.proyecto {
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
    requires java.desktop;
    requires java.sql;

    opens org.example.proyecto to javafx.fxml;
    exports org.example.proyecto;
    exports org.example.proyecto.controllers;
    exports org.example.proyecto.controllers.MenuControllers;
    exports org.example.proyecto.controllers.DetailsControllers;
    opens org.example.proyecto.controllers to javafx.fxml;
    opens org.example.proyecto.controllers.MenuControllers to javafx.fxml;
    opens org.example.proyecto.controllers.DetailsControllers to javafx.fxml;

}