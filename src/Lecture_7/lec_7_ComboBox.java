package Lecture_7;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.ArrayList;

public class lec_7_ComboBox extends Application {

    static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        Label titleLabel = new Label("ComboBox");

        ObservableList<String> studentNames = FXCollections.observableArrayList("Ali", "Ahmad", "Esraa", "Tamer", "Eman");

        ComboBox<String> studentComboBox = new ComboBox<>(studentNames);

        studentComboBox.setFocusTraversable(false);
        studentComboBox.setValue("Eman");
        studentComboBox.setEditable(true);
        studentComboBox.setDisable(true);
        studentComboBox.setVisible(false);


        ComboBox<Integer> numberComboBox = new ComboBox<>();

        numberComboBox.setFocusTraversable(false);

        for (int number = 0; number < 10; number++) {
            numberComboBox.getItems().add(number);
        }

        numberComboBox.setValue(5);


        ComboBox<String> nameComboBox = new ComboBox<>();

        nameComboBox.setFocusTraversable(false);

        nameComboBox.getItems().addAll("Kamal", "Ali", "Omar", "Kamel");

        nameComboBox.setValue("Kamal");



        ArrayList<String> studentList = new ArrayList<>();

        studentList.add("Kamal");
        studentList.add("Ahmad");
        studentList.add("Ali");
        studentList.add("Omar");


        ObservableList<String> observableStudentList = FXCollections.observableArrayList(studentList);

        ComboBox<String> arrayListComboBox = new ComboBox<>(observableStudentList);

        arrayListComboBox.setFocusTraversable(false);
        arrayListComboBox.setValue("Kamal");



        VBox root = new VBox(25, titleLabel, numberComboBox, studentComboBox, nameComboBox, arrayListComboBox);


        Scene scene = new Scene(root, 720, 410);

        primaryStage.setTitle("ComboBox Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

