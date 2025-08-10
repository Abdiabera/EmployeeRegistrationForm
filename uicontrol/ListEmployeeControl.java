/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.uicontrol;

import cit239spring2020AbdiAberaBrainMarcelo.controller.ListEmployeeController;
import java.util.Date;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author marce
 */
public class ListEmployeeControl extends Application {

    // create a text filed
    protected Date dateText = new Date();
    protected Text displayDate = new Text(50, 10, dateText.toString());
    protected Text text = new Text(50, 50, "List of Employees:\n------------------");

    protected BorderPane getPane() {
        HBox paneForButtons = new HBox(20);
        Button btListE = new Button("ListEmployees");   // create a button 
        paneForButtons.getChildren().add(btListE); //add button to pane
        paneForButtons.setAlignment(Pos.CENTER);
        paneForButtons.setStyle("-fx-border-color: green");//style properties in JavaFX are called JavaFX CSS. In JavaFX, a style property is defined with a prefix 

        //create a border pane
        BorderPane pane = new BorderPane();
        pane.setBottom(paneForButtons);

        Pane paneForText = new Pane();
        paneForText.getChildren().addAll(displayDate, text); // add buttons to the bottom
        pane.setCenter(paneForText);

        btListE.setOnAction(employeesStr -> {
            String employees;

            employees = callListController();

            Text text2 = new Text(50, 80, employees);

            Pane paneForText2 = new Pane();

            paneForText2.getChildren().addAll(displayDate, text2);
            pane.setCenter(paneForText2);
        });

        return pane;

    }

    @Override // Override the start method in the Application class
    public void start(Stage primaryStage) {
        // Create a scene and place it in the stage
        Scene scene = new Scene(getPane(), 450, 200);
        primaryStage.setTitle("Add Employee"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
    }

    // Method to handle event
    private String callListController() {
        // first we do not have employee
        String employees = null;

        ListEmployeeController employeeController
                = new ListEmployeeController();

        return employees;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
