/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.service;

import cit239spring2020AbdiAberaBrainMarcelo.domain.Employee;
import cit239spring2020AbdiAberaBrainMarcelo.fao.ListEmployeeFao;

import java.util.ArrayList;


/**
 *
 * @author marce
 */
public class ListEmployee implements  ListEmployeeAPI {
    
    // list employess
    @Override
    
    public ArrayList<Employee> listEmployee(){
        ArrayList<Employee> employees;
        
        ListEmployeeFao ListEmployee = new ListEmployeeFao();
        
        // Call to fao
        employees = ListEmployee.getEmployee();
        
        return employees;
    
    
    
}
}
