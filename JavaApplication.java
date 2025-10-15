/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author 6321596
 */
public class JavaApplication extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
  
        final double SCENE_WIDTH = 520.0;
        final double SCENE_HEIGHT = 520.0;

        final int X1 = 10, Y1 = 10;
        final int X2 = 60, Y2 = 60;
        final int X3 = 110, Y3 = 110;

        final int WIDTH1 = 500, HEIGHT1 = 500;
        final int WIDTH2 = 400, HEIGHT2 = 400;
        final int WIDTH3 = 300, HEIGHT3 = 300;

        final int CENTER_X = 260, CENTER_Y = 260, RADIUS = 150;
        
        Rectangle r1 = new Rectangle(WIDTH1, HEIGHT1);
        r1.setX(X1);
        r1.setY(Y1);
        r1.setStroke(Paint.valueOf("black"));
        r1.setFill(null);
        
        Rectangle r2 = new Rectangle(WIDTH2, HEIGHT2);
        r2.setX(X2);
        r2.setY(Y2);
        r2.setStroke(Paint.valueOf("black"));
        r2.setFill(null);
        
        Rectangle r3 = new Rectangle(WIDTH3, HEIGHT3);
        r3.setX(X3);
        r3.setY(Y3);
        r3.setStroke(Paint.valueOf("black"));
        r3.setFill(null);
        
        Line line1 = new Line(X1, Y1, X3, Y3);
        Line line2 = new Line(X1 + WIDTH1, Y1, X3 + WIDTH3, Y3);
        Line line3 = new Line(X1, Y1 + HEIGHT1, X3, Y3 + HEIGHT3);
        Line line4 = new Line(X1 + WIDTH1, Y1 + HEIGHT1, X3 + WIDTH3, Y3 + HEIGHT3);

        Circle circle = new Circle(CENTER_X, CENTER_Y, RADIUS);
        circle.setStroke(Color.BLACK);
        
        Pane pane = new Pane(r1, r2, r3, line1, line2, line3, line4, circle);
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
