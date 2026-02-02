module com.senai.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.senai.demo to javafx.fxml;
    exports com.senai.demo;
}