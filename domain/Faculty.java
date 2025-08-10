/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.domain;

import cit239spring2020AbdiAberaBrainMarcelo.domain.EmployeeName;
import java.util.ArrayList;

/**
 *
 * @author marce
 */
public class Faculty extends Person {
   /* EmployeeName name;
    EmployeeAddress address;
    BirthDay birthday;*/
    private int id;
    private ArrayList<Department> departmentList;
    
    
    // get the name
    public Faculty (EmployeeName name){
        super(name);
        
    }
    // set and get id
    
    public void setId(int id){
        this.id=id;
    }
    
    public int getId(){
        return id;
    }
    
}
