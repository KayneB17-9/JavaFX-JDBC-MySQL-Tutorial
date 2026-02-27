module com.example.javafxjdbcmysqltutorial {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxjdbcmysqltutorial to javafx.fxml;
    exports com.example.javafxjdbcmysqltutorial;
}