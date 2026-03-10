module com.example.javafxjdbcmysqltutorial {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.javafxjdbcmysqltutorial to javafx.fxml;
    exports com.example.javafxjdbcmysqltutorial;
}