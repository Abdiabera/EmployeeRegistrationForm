/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.controller;


import java.util.ArrayList;

import cit239spring2020AbdiAberaBrainMarcelo.domain.Employee;
import cit239spring2020AbdiAberaBrainMarcelo.service.ListEmployee;
import cit239spring2020AbdiAberaBrainMarcelo.service.AddEmployeeAPI;
import cit239spring2020AbdiAberaBrainMarcelo.service.ListEmployeeAPI;
import static javafx.application.Application.launch;

/**
 *
 * @author marce
 */
public class ListEmployeeController {
    
    
    // create a class with list of employee
    public String ListEmployee(){
        
        // i will create a array list to store the employees information 
        
        ArrayList <Employee> employees;
        
        String employeeSts= "Id name\n------------\n";
        
        ListEmployeeAPI employeeList = new ListEmployee();
        
        employees= employeeList.listEmployee();
       
        
        // create a loop for to look for all employees in the list 
        // and get the name, id, email, address 
        for (Employee employee: employees){
            
            employeeSts = employeeSts+employee.getId()+ "id" +
                    employee.getEmployeeName()+"name"+
                    "\n";
            // i will add more information
            
            
            
        
        
        }
        
        
        return employeeSts;
        
    
    }
    public static void main(String[] args) {
        launch(args);
    }
    
}
