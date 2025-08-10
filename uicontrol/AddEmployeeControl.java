package cit239spring2020AbdiAberaBrainMarcelo.uicontrol;

import cit239spring2020AbdiAberaBrainMarcelo.controller.AddEmployeeController;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

/**
 *
 * @author marce
 */
public class AddEmployeeControl extends Application { // construct application

    //write something hire!
    private TextField field1 = new TextField();
    private TextField field2 = new TextField();
    private TextField field3 = new TextField();
    private TextField field4 = new TextField();
    private TextField field5 = new TextField();
    private TextField field6 = new TextField();
    private TextField field7 = new TextField();

    @Override //override the start method in our application 
    public void start(Stage primaryStage) {

        /* GridPane arrages nodes in a grid
        and each nodes are placed in a specific column and row index*/
        // create a pane
        GridPane pane = new GridPane();

        // set the pane properties 
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
        pane.setHgap(10.5);
        pane.setVgap(10.5);

        // Place nodes in the pane
        pane.add(new Label("First Name:"), 0, 0);
        pane.add(field1, 1, 0);
        pane.add(new Label("MI:"), 0, 1);
        pane.add(field2, 1, 1);
        pane.add(new Label("Last Name:"), 0, 2);
        pane.add(field3, 1, 2);
        pane.add(new Label("email:"), 2, 2);
        pane.add(field4, 0, 3);
        pane.add(new Label("employeePhone:"), 1, 3);
        pane.add(field5, 2, 3);
        pane.add(new Label("dataHire:"), 3, 3);
        pane.add(field6, 0, 4);
        pane.add(new Label("employeeId:"), 1, 4);
        pane.add(field7, 2, 4);

// add button
        Button btAdd = new Button("Add Name");
        pane.add(btAdd,3, 4);
        GridPane.setHalignment(btAdd, HPos.RIGHT);

        btAdd.setOnAction(e -> callAddController());

        // Create a scene and place it into the stage
        Scene scene = new Scene(pane);
        primaryStage.setTitle("ShowG ridPane"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage

        // Method to handle event
    }

    private void callAddController() {
        String firstName;
        String lastName;
        String email;
        int employeePhone;
        String dataHire;
        int employeeId;

        firstName = field1.getText();
        lastName = field3.getText();
        email = field5.getText();
        dataHire= field6.getText();
        

        AddEmployeeController employeeController
                = new AddEmployeeController(firstName, lastName);

        employeeController.register();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
