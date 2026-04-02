package com.example.numbercounter;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class NumberCounter extends Application {

    private int counterCore = 0;

    public void start(Stage mainStage) {

        Label countLabel = new Label("0");
        countLabel.setId("countLabel");
        countLabel.setStyle("-fx-font-size: 32px;");

        Button increaseButton = new Button("Increase");
        increaseButton.setId("increaseButton");

        Button decreaseButton = new Button("Decrease");
        decreaseButton.setId("decreaseButton");

        increaseButton.setOnAction(evt -> updateValue(countLabel, 1));
        decreaseButton.setOnAction(evt -> updateValue(countLabel, -1));

        HBox controlRow = new HBox(18, decreaseButton, increaseButton);
        controlRow.setAlignment(Pos.CENTER);

        VBox rootLayer = new VBox(22, countLabel, controlRow);
        rootLayer.setAlignment(Pos.CENTER);

        Scene scenePack = new Scene(rootLayer, 270, 170);

        mainStage.setTitle("Number Counter");
        mainStage.setScene(scenePack);
        mainStage.show();
    }

    private void updateValue(Label displayRef, int change) {
        counterCore += change;
        displayRef.setText(Integer.toString(counterCore));
    }

    public static void main(String[] args) {
        launch(args);
    }
}