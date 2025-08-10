/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.controller;

// import the domain. employeeName package for get the name iinformation
import cit239spring2020AbdiAberaBrainMarcelo.domain.EmployeeName;
import cit239spring2020AbdiAberaBrainMarcelo.service.AddEmployee;
import cit239spring2020AbdiAberaBrainMarcelo.service.AddEmployeeAPI;
import static javafx.application.Application.launch;

/**
 *
 * @author marcelo
 */
public class AddEmployeeController {

    private String firstName;
    private String lastName;

    public AddEmployeeController(String firstName, String lastName) {
        // throw new UnsupportedOperationException("Not supported yet.");
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void register() {
        //throw new UnsupportedOperationException("Not supported yet."); 
        EmployeeName name = new EmployeeName(firstName, lastName);

        AddEmployeeAPI addemployee = new AddEmployee(name);

        addemployee.registerEmployee();

    }

    public static void main(String[] args) {
        launch(args);
    }

}
