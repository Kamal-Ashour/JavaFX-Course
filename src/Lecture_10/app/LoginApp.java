package Lecture_10.app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class LoginApp extends Application {
    static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent Test = FXMLLoader.load(getClass().getResource("/Lecture_10/view/LoginView.fxml"));

        Scene scene = new Scene(Test);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                Dialog dialog = new Dialog();
                dialog.setTitle("Final Project");
                dialog.setHeaderText("Exit ? ");
                dialog.setContentText("Are You Sure ? ");

                ButtonType buttonTypeYesToExit = new ButtonType("Yes", ButtonBar.ButtonData.YES);
                ButtonType buttonTypeNoToExit = new ButtonType("No", ButtonBar.ButtonData.NO);

                dialog.getDialogPane().getButtonTypes().addAll(buttonTypeNoToExit, buttonTypeYesToExit);
                if (dialog.showAndWait().get() == buttonTypeYesToExit) {
                    stage.close();
                    Platform.exit();
                }

            }
        });

        stage.setScene(scene);
        stage.show();
    }
}
