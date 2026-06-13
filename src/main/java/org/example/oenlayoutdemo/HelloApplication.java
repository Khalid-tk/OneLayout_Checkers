package org.example.oenlayoutdemo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    CheckerBoard board;

    Button resignbutton;
    Button newGameButton;

    Label message;

    int clickCount;

    public void start(Stage stage) throws IOException {
        board = new CheckerBoard();
        board.draw();

        newGameButton = new Button("New Game");
        newGameButton.setOnAction(e -> doNEwGame());

        resignbutton = new Button("Resign");
        resignbutton.setOnAction(e -> doResign());

        message = new Label("Click \"New Game\" to start the game!");
        message.setTextFill(Color.rgb(100,255,100));
        message.setFont(Font.font(null, FontWeight.BOLD, 18));

        board.relocate(20,20);
        newGameButton.relocate(370, 120);
        resignbutton.relocate(370, 200);
        message.relocate(20, 370);

        resignbutton.setManaged(false);
        resignbutton.resize(100, 30);
        newGameButton.setManaged(false);
        newGameButton.resize(100, 30);

        Pane root = new Pane();

        root.setPrefWidth(500);
        root.setPrefHeight(420);

        root.getChildren().addAll(newGameButton, resignbutton, message);
        root.setStyle("-fx-background-color: darkgreen; -fx-border-color: darkred; -fx-border-width: 3;");
        Scene scene = new Scene(root);
        stage.setTitle("Doing your own layout!");
        stage.setScene(scene);
        stage.show();
    }

    private void doResign() {
        clickCount++;
        if (clickCount == 1) {
            message.setText("First Click \"Resign\" was clicked.");
        }
        else {
            message.setText("Click no. " + clickCount + "\"Resign\" was clicked.");
        }
    }

    private void doNEwGame() {
        clickCount++;
        if (clickCount == 1) {
            message.setText("First Click \"New Game\" was clicked.");
        }
        else {
            message.setText("Click no. " + clickCount + "\"New Game!\" was clicked.");
        }
    }

    private class CheckerBoard extends Canvas {

        public CheckerBoard() {
            super(324, 324);
        }

        public void draw() {
            GraphicsContext g = getGraphicsContext2D();

            g.setStroke(Color.DARKRED);
            g.setLineWidth(2);
            g.strokeRect(1, 1, 322,322);

            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if (row % 2 ==  col % 2) {
                        g.setFill(Color.LIGHTGRAY);
                    }
                    else {
                        g.setFill(Color.GRAY);
                    }
                    g.fillRect(2 + col*40, 2 + row*40, 40, 40);
                }
            }
        }

        public void relocate(int i, int i1) {
        }
    }
}
