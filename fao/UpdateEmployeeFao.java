/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.fao;
import cit239spring2020AbdiAberaBrainMarcelo.domain.EmployeeName;
import cit239spring2020AbdiAberaBrainMarcelo.domain.Employee;

import java.util.ArrayList;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.EOFException;
import java.io.FileOutputStream;

/**
 *
 * @author marce
 */
public class UpdateEmployeeFao {
    ArrayList<Employee> employees = new ArrayList<Employee>();

    
    // method to update the information 
    
    public void update(int id, String lastName) {
        
        getEmployeeList();
        
        
        int i;
        for (Employee employee : employees){
            if(employee.getId() == id){
                i = employee.indexOf(employee);
                employee.getEmployeeName().setlastName(lastName);
            }
        }
        save();
    }
    
    // Get list of employee
    public void getEmployeeList(){
        
        try{
            try ( 
                DataInputStream employeeInput = 
                    new DataInputStream(new FileInputStream("EmployeeInf.dat"))) {
                // Read student data
                while(true) {
                    int id;
                    String firstName;
                    String lastName;
                    
                    id = employeeInput.readInt();
                    firstName = employeeInput.readUTF();
                    lastName = employeeInput.readUTF();
                    
                    EmployeeName name = new  EmployeeName(firstName, lastName);
                    Employee employee = new Employee(name);
                    employee.setId(id);
                    
                    employees.add(employee);
                }
            }
        }
        catch(EOFException ex){
            
        }
        catch(IOException ex){
            
        }
    }
    
    // Save update to file
    private void save(){
        
        try (
            DataOutputStream employeeFile = 
                    new DataOutputStream(new FileOutputStream("EmployeeInf.dat"));
            ) {
            
            for (Employee employee : employees){
                
                // Output change into file
                employeeFile.writeInt(employee.getId());
                employeeFile.writeUTF(employee.getEmployeeName().getfirstName());
                employeeFile.writeUTF(employee.getEmployeeName().getlastName());
            } 
        }
        catch (IOException ex){
            
        }
        
       
    }
    
}
