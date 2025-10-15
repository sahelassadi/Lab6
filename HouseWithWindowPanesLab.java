/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author 6321596
 */
public class HouseWithWindowPanesLab extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        final int BASE_X = 0, BASE_Y = 400;
        final int BASE_WIDTH = 450, BASE_HEIGHT = 50;
        
        final int BASE_X_WALL = 115, BASE_Y_WALL = 200;
        final int BASE_WIDTH_WALL = 225, BASE_HEIGHT_WALL = 200;
        

        Rectangle grass = new Rectangle(BASE_X, BASE_Y, BASE_WIDTH, BASE_HEIGHT);
        grass.setStroke(Color.GREEN);
        grass.setFill(Color.GREEN);
        
        Rectangle grey = new Rectangle(BASE_X_WALL, BASE_Y_WALL, BASE_WIDTH_WALL, BASE_HEIGHT_WALL);
        grey.setStroke(Color.BLACK);
        grey.setFill(Color.LIGHTGREY);

        Pane pane = new Pane(grass, grey);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
        stage.setTitle("House with Window Panes");

    }
}
