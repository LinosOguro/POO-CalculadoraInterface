package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class App extends Application{
    public static final int WIDTH=275;
    public static final int HEIGHT=345;

    public void start(Stage stage) { 
        TextField display = new TextField("0");
        display.setPrefHeight(50);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 18px");

        Button btnLimpar = new Button("CE");
        btnLimpar.setPrefSize(60, 50);

        TilePane botoes = new TilePane();
        botoes.setPrefColumns(4);
        botoes.setHgap(5);
        botoes.setVgap(5);
        botoes.setPadding(new Insets(10));

        String[] labels = {"1", "2", "3", "+",
                           "4", "5", "6", "-",
                           "7", "8", "9", "*",
                           ".", "0", "=", "/"};

        for (String txt : labels) {
            Button btn = new Button(txt);
            btn.setPrefSize(60, 60);
            botoes.getChildren().add(btn);
        }

        HBox top = new HBox(display, btnLimpar);
        top.setSpacing(5);
        top.setPadding(new Insets(10));

        BorderPane bp = new BorderPane();
        bp.setTop(top);
        bp.setCenter(botoes);

        Scene scn = new Scene(bp, WIDTH, HEIGHT);
        stage.setTitle("Calculadora");
        stage.setScene(scn);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
