package Lecture_11.controller;

import Lecture_11.app.AdmissionApp;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField tf_user;

    @FXML
    private TextField tf_pass;

    @FXML
    private Button btn_login;


    @FXML
    public void Login_test() throws IOException {
        if (tf_user.getText().equals("admin") && tf_pass.getText().equals("admin")) {
            Stage stage = new Stage();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Lecture_11/view/Admission.fxml"));

            Parent root = loader.load();
            root.setOnKeyPressed(e->{
                if (e.getCode() == KeyCode.ESCAPE) {
                            Dialog dialog = new Dialog();
                            dialog.setTitle(AdmissionApp.title);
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
                if (e.getCode() == KeyCode.F) {
                            TextInputDialog textInputDialog = new TextInputDialog();
                            textInputDialog.setTitle("");
                            textInputDialog.setHeaderText("Find");
                            textInputDialog.setContentText("Enter Your Student Name");
                            textInputDialog.getEditor().setPromptText("Student Name ");
                            textInputDialog.showAndWait();
                            System.out.println(textInputDialog.getEditor().getText());

                        }
                    });
            root.setFocusTraversable(true);
            AdmissionController c = loader.getController();
            c.messageTitle(tf_user.getText());
            stage.setScene(new Scene(root));
            stage.setTitle(AdmissionApp.title);
            stage.setResizable(false);
            stage.show();
            Stage loginStage = (Stage) btn_login.getScene().getWindow();
            loginStage.close();
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
