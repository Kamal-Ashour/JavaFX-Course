package Lecture_12.controller;

import Lecture_12.app.AdmissionApp;
import Lecture_12.model.Student;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AdmissionController implements Initializable {

    @FXML
    private Label label_title;
    @FXML
    private ToggleGroup gender;
    @FXML
    private TableView<Student> Table_Students;
    @FXML
    private TableColumn<Student, Integer> Table_Colums_Id;
    @FXML
    private TableColumn<Student, String> Table_Colums_Name;
    @FXML
    private TableColumn<Student, String> Table_Colums_Level;
    @FXML
    private TableColumn<Student, Double> Table_Colums_GPA;
    @FXML
    private TableColumn<Student, String> Table_Colums_Major;
    @FXML
    private TableColumn<Student, String> Table_Colums_Gender;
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
    private Button button_save;
    @FXML
    private Button button_exit;

    ObservableList<Student> List;
    int SelectedIndex;
    @FXML
    private Button button_edit;
    @FXML
    private Button button_delete;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        CB_Major.getItems().addAll("Computer Science", "Cyber Security", "Software Engineering");
        createData();
        fillTable();
    }

    private void fillTable() {
        Table_Students.setItems(List);
        Table_Colums_Id.setCellValueFactory(new PropertyValueFactory<Student, Integer>("studentId"));
        Table_Colums_Name.setCellValueFactory(new PropertyValueFactory<Student, String>("studentName"));
        Table_Colums_Gender.setCellValueFactory(new PropertyValueFactory<Student, String>("gender"));
        Table_Colums_GPA.setCellValueFactory(new PropertyValueFactory<Student, Double>("GPA"));
        Table_Colums_Level.setCellValueFactory(new PropertyValueFactory<Student, String>("level"));
        Table_Colums_Major.setCellValueFactory(new PropertyValueFactory<Student, String>("major"));
    }


    private void createData() {
        ArrayList<Student> ListStudent = new ArrayList<>();
        ListStudent.add(new Student("1001", "Ahmad Ali", "Male", "Cyber Security", "Level 2", 85.5, LocalDate.of(2005, 3, 12), "", "Good student"));
        ListStudent.add(new Student("1002", "Sara Khaled", "Female", "Computer Science", "Level 3", 92.0, LocalDate.of(2004, 7, 20), "", "Excellent"));
        ListStudent.add(new Student("1003", "Omar Hassan", "Male", "Software Engineering", "Level 1", 78.5, LocalDate.of(2006, 1, 15), "", "New student"));
        ListStudent.add(new Student("1004", "Maya Samir", "Female", "Cyber Security", "Level 4", 88.0, LocalDate.of(2003, 11, 5), "", "Very good"));
        ListStudent.add(new Student("1005", "Khaled Nasser", "Male", "Cyber Security", "Level 2", 81.5, LocalDate.of(2005, 5, 18), "", "Good"));
        ListStudent.add(new Student("1006", "Lina Ahmad", "Female", "Computer Science", "Level 3", 95.0, LocalDate.of(2004, 9, 25), "", "Excellent"));
        List = FXCollections.observableArrayList(ListStudent);
    }

    public void messageTitle(String data) {
        label_title.setText("Welcome " + data);
    }

    @FXML
    private void addStudent() {
        if (isValid()) {
            List.add(getData());
        } else {
            label_title.setText("All Field Reqiured");
        }
    }

    private Student getData() {
        String id = TF_Id.getText().trim();
        String name = TF_Name.getText().trim();
        String gender = RB_Gender_Male.isSelected()
                ? "Male" : "Female";
        String major = CB_Major.getValue();
        String level = TF_Level.getText().trim();
        double gpa = Double.parseDouble(TF_GPA.getText().trim());
        LocalDate birthDate = DP_BirthDate.getValue();
        String imagePath = "";
        String notes = TA_Notes.getText().trim();
        return new Student(
                id, name, gender, major, level,
                gpa, birthDate, imagePath, notes
        );
    }

    @FXML
    public void getSelected() {
        SelectedIndex = Table_Students.getSelectionModel().getSelectedIndex();
        if (SelectedIndex <= -1) {
            return;
        }

        Student student = Table_Students.getSelectionModel().getSelectedItem();

        TF_Id.setText(student.getStudentId());
        TF_Name.setText(student.getStudentName());
        TF_GPA.setText(String.valueOf(student.getGPA()));
        TF_Level.setText(student.getLevel());
        CB_Major.setValue(student.getMajor());
        DP_BirthDate.setValue(student.getBirthDate());
        RB_Gender_Male.setSelected(student.getGender().equals("Male"));
        RB_Gender_Female.setSelected(student.getGender().equals("Female"));
        TA_Notes.setText(student.getNotes());
        button_save.setVisible(button_save.isDisable());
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
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*png", "*.jpg"));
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
        List.set(SelectedIndex,getData());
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
        button_save.setVisible(true);

    }


    @FXML
    public void deleteStudent() {
        if (SelectedIndex <= -1) {
            return;
        }
        Table_Students.getItems().remove(SelectedIndex);
        SelectedIndex=-1;
        clear();

    }
}
