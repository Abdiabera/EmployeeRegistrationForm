/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.uicontrol;

import cit239spring2020AbdiAberaBrainMarcelo.controller.UpdateEmployeeController;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author marce
 */
public class UpdateEmployeeControl extends Application {
    
    private TextField field1 = new TextField();
    private TextField field2 = new TextField();
    private TextField field3 = new TextField();
    private TextField field4 = new TextField();
    private TextField field5 = new TextField();
    private TextField field6 = new TextField();
    private TextField field7 = new TextField();
    
    @Override
    public void start(Stage primaryStage) {

        // create a pane
        GridPane pane = new GridPane();
        //==================
        // set its properties
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
        pane.setHgap(10.5);
        pane.setVgap(10.5);

        //======================
        // place nodes in the pane 
        pane.add(new Label("EmployeeId:"), 0, 0);
        pane.add(field1, 1, 0);
        pane.add(new Label("New last name:"), 0, 2);
        pane.add(field2, 1, 2);
        pane.add(new Label(" new email:"), 2, 2);
        pane.add(field4, 0, 3);
        pane.add(new Label("new employeePhone:"), 1, 3);
        pane.add(field5, 2, 3);
        pane.add(new Label("New position:"), 1, 4);
        pane.add(field7, 2, 4);

        //================
        // create a new button for update
        Button btn = new Button("Update last Name");
        Button btAdd = new Button("Add ");
        
        pane.add(btAdd,3, 4);
        
        GridPane.setHalignment(btn, HPos.RIGHT);
        btn.setOnAction(new EventHandler<ActionEvent>() {
            
            @Override
            public void handle(ActionEvent event) {
                
            }
        });

        // create a  scene and place it into stage
        Scene scene = new Scene(pane);
        primaryStage.setTitle("ShowGridPane"); // stage title
        primaryStage.setScene(scene);// scene into stage
        primaryStage.show(); // display the window 
    }

    // method to hand the event 
    private void callUpdateController() {
        int EmployeeId;
        String lastName;
        
        EmployeeId = Integer.parseInt(field1.getText());
        lastName = field2.getText();
        
        UpdateEmployeeController employeeController
                = new UpdateEmployeeController();
        
        employeeController.update(EmployeeId, lastName, lastName, lastName);
        
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
