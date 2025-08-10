/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiBrainMarcelo.fao;

import cit239spring2020AbdiBrainMarcelo.domain.Employee;
import cit239spring2020AbdiBrainMarcelo.domain.EmployeeName;

import java.util.ArrayList;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.EOFException;




/**
 *
 * @author marcelo
 */
// list the employee 
public class ListEmployeeFao {
    
    // return the list of employees
    public ArrayList<Employee> getEmployee() {
        
        ArrayList<Employee> employees =new ArrayList<Employee> ();
        
        employees= getEmployee (); // i have to get employeelist
        
        return employees;
                
               
    }
        
    // return the list of employee

    public ArrayList<Employee> getEmployeelist() {
        
         ArrayList<Employee> employees =new ArrayList<Employee> ();
         try{
            try ( //
                DataInputStream employeeInput = 
                    new DataInputStream(new FileInputStream("EmployeeInf.dat"))) {
                // Read employee data
                while(true) {
                    int id;
                    String firstName;
                    String lastName;
                    
                    id = employeeInput.readInt();
                    firstName = employeeInput.readUTF();
                    lastName = employeeInput.readUTF();
                    
                    EmployeeName name = new EmployeeName(firstName, lastName);
                    Employee employee = new Employee(name);
                    employee.setId(id);
                    
                    employee.add(employee);
                }
            }
        }
        catch(EOFException ex){
            
        }
        catch(IOException ex){
            
        }
        
        return employees;
    }
         
         
    }
        
    

