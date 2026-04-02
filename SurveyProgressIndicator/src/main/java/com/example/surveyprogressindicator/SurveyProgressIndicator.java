package com.example.surveyprogressindicator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SurveyProgressIndicator extends Application {

    @Override
    public void start(Stage stage) {

        int fieldWidth = 280;

        TextField name = new TextField();
        TextField birth = new TextField();
        TextField gender = new TextField();
        TextField number = new TextField();
        TextField email = new TextField();

        name.setPrefWidth(fieldWidth);
        birth.setPrefWidth(fieldWidth);
        gender.setPrefWidth(fieldWidth);
        number.setPrefWidth(fieldWidth);
        email.setPrefWidth(fieldWidth);

        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(fieldWidth);

        Label message = new Label();

        Runnable updateProgress = () -> {
            int filled = 0;

            if (!name.getText().trim().isEmpty()) filled++;
            if (!birth.getText().trim().isEmpty()) filled++;
            if (!gender.getText().trim().isEmpty()) filled++;
            if (!number.getText().trim().isEmpty()) filled++;
            if (!email.getText().trim().isEmpty()) filled++;

            progressBar.setProgress(filled / 5.0);
        };

        name.textProperty().addListener((o, a, b) -> updateProgress.run());
        birth.textProperty().addListener((o, a, b) -> updateProgress.run());
        gender.textProperty().addListener((o, a, b) -> updateProgress.run());
        number.textProperty().addListener((o, a, b) -> updateProgress.run());
        email.textProperty().addListener((o, a, b) -> updateProgress.run());

        Button submit = new Button("Submit");

        submit.setOnAction(e -> {
            if (name.getText().isEmpty() ||
                    birth.getText().isEmpty() ||
                    gender.getText().isEmpty() ||
                    number.getText().isEmpty() ||
                    email.getText().isEmpty()) {

                message.setText("All fields are required");
            } else {
                message.setText("Thank you for answering");
            }
        });

        VBox form = new VBox(10);
        form.setAlignment(Pos.TOP_LEFT);

        form.getChildren().addAll(
                new Label("Full Name"), name,
                new Label("Date of Birth"), birth,
                new Label("Gender"), gender,
                new Label("Contact Number"), number,
                new Label("Email Address"), email
        );

        VBox buttonBox = new VBox(submit);
        buttonBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(12);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.TOP_CENTER);

        root.getChildren().addAll(
                progressBar,
                form,
                buttonBox,
                message
        );

        Scene scene = new Scene(root, 400, 450);

        stage.setTitle("Survey Progress Indicator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}