/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.service;

import cit239spring2020AbdiAberaBrainMarcelo.fao.UpdateEmployeeFao;

/**
 *
 * @author marce
 */
public class UpdateEmployee implements UpdateEmployeeAPI {
    
    // method to request update
    public void updateStudent(int id, String lastName){
        
        UpdateEmployeeFao updateStudent = new UpdateEmployeeFao();
        
        // Call to fao
        updateStudent.update(id, lastName);
    }

    @Override
    public void updateEmployee(int id, String lastName) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    
}
