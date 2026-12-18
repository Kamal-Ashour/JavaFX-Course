package Lecture_10.controller;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.net.URL;
import java.util.ResourceBundle;

public class StoreController implements Initializable {

    @FXML
    private Label label_title;
    @FXML
    private ToggleGroup gender;
    @FXML
    private TextField TF_Name;
    @FXML
    private TextField TF_Id;
    @FXML
    private TextField TF_Address;
    @FXML
    private TextField TF_Age;
    @FXML
    private RadioButton RB_Gender_male;
    @FXML
    private RadioButton RB_Gender_female;
    @FXML
    private TableColumn Table_Colums_Id;
    @FXML
    private TableColumn Table_Colums_Name;
    @FXML
    private TableColumn Table_Colums_Age;
    @FXML
    private TableColumn Table_Colums_Address;
    @FXML
    private Button button_save;
    @FXML
    private Button button_edit;
    @FXML
    private Button button_clear;
    @FXML
    private Button button_exit;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void messageTitle(String data){
        label_title.setText("Welcome "+ data);
    }

    @FXML
    public void exit() {
        Platform.exit();

    }

    @FXML
    public void edit() {
    }

    @FXML
    public void save() {
    }

    @FXML
    public void clear() {
    }
}
