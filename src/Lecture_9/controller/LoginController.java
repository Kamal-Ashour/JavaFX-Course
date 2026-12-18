
package Lecture_9.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField tf_user;

    @FXML
    private TextField tf_pass;

    @FXML
    private Button btn_login;


    @javafx.fxml.FXML
    public void Login_test() {
        tf_user.setText("test");
        tf_pass.setText("data");
        System.out.println(" Test Login");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
