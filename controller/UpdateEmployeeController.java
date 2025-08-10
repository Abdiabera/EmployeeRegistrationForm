/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbiBrainMarcelo.controller;
import cit239spring2020AbiBrainMarcelo.service.UpdateEmployee;
import cit239spring2020AbiBrainMarcelo.service.UpdateEmployeeAPI;


/**
 *
 * @author marcelo 
 */
public class UpdateEmployeeController {
    
    public void update (int id, String lastName, String email, String department) {
    
    UpdateEmployeeAPI updateEmployee= new UpdateEmployee ();
    
   
     
     updateEmployee.updateEmployee(id, lastName);
     
     
    
    
    
    }
    
}
