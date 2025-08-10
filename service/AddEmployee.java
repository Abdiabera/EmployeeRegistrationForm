/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.service;

import cit239spring2020AbiBrainMarcelo.domain.EmployeeName;
import cit239spring2020AbiBrainMarcelo.domain.Person;
import cit239spring2020AbiBrainMarcelo.domain.Employee;
import cit239spring2020AbiBrainMarcelo.util.RandomldGenerator;
import cit239spring2020AbiBrainMarcelo.fao.AddEmployeeFao;





/**
 *
 * @author marcelo 
 */
// interfece
// service to add employee
public class AddEmployee implements AddEmployeeAPI{
    
    private EmployeeName name;
    
    // constructor receive EmployeeName objec
    public AddEmployee(EmployeeName name){
        
        this.name=name;
    }
    
    // method to register employee 

    
    
    public void registerEmployee(){
        
       Person employee = new Employee(name);
        
        int employeeId= RandomldGenerator.generateId();
        
        employee.setId(employeeId);
        
        
        
        
        AddEmployeeFao addEmployeeFao = new AddEmployeeFao(employee);
        
        // call fao
        
        addEmployeeFao.add(); 
        
       
        
    }
}
