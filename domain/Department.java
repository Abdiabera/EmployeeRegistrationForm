/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.domain;
import java.util.ArrayList;

/**
 *
 * @author marce
 */
public class Department {
    private String departmentName;
    private ArrayList<Person> Employee;
    private Person faculty;
    
    public Department(String department){
        
        this.departmentName= departmentName;
    
    
    }
    
    public void addEmployee(Employee employee){
    Employee.add(employee);
    }
    
    public ArrayList< Person> getEmployee(){
        return Employee;
    
    }
    
    public int getNumberOfEmployee(){
    return Employee.size();
    }
    
    public String getDepartmentName (){
    return departmentName;
    }
    
    public void dropEmployee(String employee){} // i have to chenge
}
