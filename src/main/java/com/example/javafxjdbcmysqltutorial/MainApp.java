package com.example.javafxjdbcmysqltutorial;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        System.out.println(getClass());
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/javafxjdbcmysqltutorial/hello-view.fxml")
        );
        Parent root = loader.load();
        stage.setTitle("User Registration");
        stage.setScene(new Scene(root, 800, 500));
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}

