package Lecture_7;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class lec_7_Slider extends Application {

     static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        // ============================= Label =============================

        Label titleLabel = new Label("Slider");
        titleLabel.setId("titleLabel");

        Label descriptionLabel = new Label("Choose your value");
        descriptionLabel.getStyleClass().add("Red");


        // ============================= Button =============================

        Button loginButton = new Button("Login");
        loginButton.setFocusTraversable(false);


        // ============================= ComboBox =============================

        ObservableList<String> studentNames = FXCollections.observableArrayList("Ali", "Ahmad", "Esraa", "Tamer", "Eman");

        ComboBox<String> studentComboBox = new ComboBox<>(studentNames);

        studentComboBox.setFocusTraversable(false);
        studentComboBox.setValue("Eman");
        studentComboBox.setEditable(true);
        studentComboBox.setDisable(true);
        studentComboBox.setVisible(false);


        // ============================= Slider =============================

        Slider valueSlider = new Slider();

        valueSlider.setMin(0);
        valueSlider.setMax(100);
        valueSlider.setValue(50);

        valueSlider.setShowTickLabels(true);
        valueSlider.setShowTickMarks(true);

        valueSlider.setOrientation(Orientation.VERTICAL);


        // ============================= Root =============================

        VBox root = new VBox(25, titleLabel, descriptionLabel, loginButton, studentComboBox, valueSlider);

        root.setPadding(new Insets(16));


        // ============================= Scene & Stage =============================

        Scene scene = new Scene(root, 720, 410);

        scene.getStylesheets().add(getClass().getResource("Styles/Style.css").toExternalForm());

        stage.setTitle("Slider Example");
        stage.setScene(scene);
        stage.show();
    }
}


