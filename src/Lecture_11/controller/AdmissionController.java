package Lecture_11.controller;


import Lecture_11.app.AdmissionApp;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

public class AdmissionController implements Initializable {

    @FXML
    private Label label_title;
    @FXML
    private ToggleGroup gender;
    @FXML
    private TableView<?> Table_Students;
    @FXML
    private TableColumn<?, ?> Table_Colums_Id;
    @FXML
    private TableColumn<?, ?> Table_Colums_Name;
    @FXML
    private TableColumn<?, ?> Table_Colums_Level;
    @FXML
    private TableColumn<?, ?> Table_Colums_GPA;
    @FXML
    private TableColumn<?, ?> Table_Colums_Major;
    @FXML
    private TableColumn<?, ?> Table_Colums_Gender;
    @FXML
    private TextField TF_Name;
    @FXML
    private TextField TF_Id;
    @FXML
    private DatePicker DP_BirthDate;
    @FXML
    private TextField TF_Level;
    @FXML
    private TextField TF_GPA;
    @FXML
    private ComboBox<String> CB_Major;
    @FXML
    private Button button_uploadImage;
    @FXML
    private ImageView IV_StudentImage;
    @FXML
    private RadioButton RB_Gender_Male;
    @FXML
    private RadioButton RB_Gender_Female;
    @FXML
    private TextArea TA_Notes;
    @FXML
    private Button button_new;
    @FXML
    private Button button_delete;
    @FXML
    private Button button_save;
    @FXML
    private Button button_exit;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        CB_Major.getItems().addAll("Computer Science", "Computer Engineering", "Software Engineering");
    }

    public void messageTitle(String data) {
        label_title.setText("Welcome " + data);
    }

    @FXML
    public void exit() {
        Dialog dialog = new Dialog();
        dialog.setTitle(AdmissionApp.title);
        dialog.setHeaderText("Exit ? ");
        dialog.setContentText("Are You Sure ? ");

        ButtonType buttonTypeYesToExit = new ButtonType("Yes", ButtonBar.ButtonData.YES);
        ButtonType buttonTypeNoToExit = new ButtonType("No", ButtonBar.ButtonData.NO);

        dialog.getDialogPane().getButtonTypes().addAll(buttonTypeNoToExit, buttonTypeYesToExit);
        if (dialog.showAndWait().get() == buttonTypeYesToExit) {
            Platform.exit();
        }
    }



    @FXML
    public void openImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(AdmissionApp.title);
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files","*png","*.jpg"));
        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            String imagePath = selectedFile.toURI().toString();
            IV_StudentImage.setImage(new Image(imagePath));
        }

    }
    private boolean isValid() {
        if (TF_Name.getText().trim().isEmpty()) {
            return false;
        }

        if (TF_Id.getText().trim().isEmpty()) {
            return false;
        }

        if (TF_GPA.getText().trim().isEmpty()) {
            return false;
        }

        if (TF_Level.getText().trim().isEmpty()) {
            return false;
        }

        if (CB_Major.getValue() == null) {
            return false;
        }

        if (DP_BirthDate.getValue() == null) {
            return false;
        }

        if (!RB_Gender_Female.isSelected() && !RB_Gender_Male.isSelected()) {
            return false;
        }
        return true;
    }

    @FXML
    public void edit() {
    }

    @FXML
    public void save() {
    }

    @FXML
    public void clear() {
        this.TF_Name.setText(null);
        this.TF_Level.setText(null);
        this.TF_GPA.setText(null);
        this.TF_Id.setText(null);
        this.IV_StudentImage.setImage(null);
        this.CB_Major.setValue(null);
        this.gender.selectToggle(null);
        this.TA_Notes.setText(null);
        this.DP_BirthDate.getEditor().setText(null);
    }

    @FXML
    public void delete() {
    }
}
