package com.example.charactercounter;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CharacterCounter extends Application {

    public void start(Stage mainWindow) {

        TextArea messageTextArea = new TextArea();
        messageTextArea.setId("messageTextArea");
        messageTextArea.setPromptText("Enter your message here...");

        TextField characterTextField = new TextField();
        characterTextField.setId("characterTextField");
        characterTextField.setPromptText("Enter a character");

        Button countButton = new Button("Count");
        countButton.setId("countButton");

        Label countLabel = new Label("Count: 0");
        countLabel.setId("countLabel");

        countButton.setOnAction(e -> {
            String textSource = messageTextArea.getText();
            String charInput = characterTextField.getText();

            int total = 0;

            if (charInput != null && charInput.length() > 0) {
                char target = charInput.charAt(0);

                for (int i = 0; i < textSource.length(); i++) {
                    if (textSource.charAt(i) == target) {
                        total++;
                    }
                }
            }

            countLabel.setText("Count: " + total);
        });

        VBox layoutRoot = new VBox(12, messageTextArea, characterTextField, countButton, countLabel);
        layoutRoot.setAlignment(Pos.CENTER);
        layoutRoot.setStyle("-fx-padding: 15;");

        Scene mainScene = new Scene(layoutRoot, 320, 300);

        mainWindow.setTitle("Character Counter");
        mainWindow.setScene(mainScene);
        mainWindow.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
