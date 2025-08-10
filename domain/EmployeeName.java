/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.domain;

/**
 *
 * @author marcelo
 */
public class EmployeeName {

    String firstName;
    String lasName;
    private String email;
    private int employeePhone;
    private String dataHire;
    private int employeeId;
    // add first and last name to the constructor

    private String lastName;

    public EmployeeName(String firstName,String lastName,String email,int employeePhone,String dataHire, int employeeId) {
        this.firstName =firstName ;
        this.lasName = lasName;
        this.email = email;
        this.employeePhone = employeePhone;
        this.dataHire = dataHire;
        this.employeeId = employeeId;

    }

    public EmployeeName(String firstName, String lastName) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    

    // set the first and last name
    public void setfirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getfirstName() {
        return firstName;
    }
    
    //========================
    

    public void setlastName(String firstName) {
        this.firstName = firstName;
    }

    public String getlastName() {
        return lastName;
    }
    //=====================
    public void setemail(){
        this.email=email;
    }
    
    public String getemail(){
        return email;
    }
    //======================
    public void setemployeePhone(){
        this.employeePhone=employeePhone;
    }
    
    public int getemployeePhone(){
        return employeePhone;
    }
    
    //==============
    public void setdataHire(){
        this.dataHire=dataHire;
    }
    
    public String getdataHire(){
        return dataHire;
    }

    public void setemployeeId(int employeeId) {
        this.employeeId=employeeId;
    }

    public int getemployeeId(int employeeId) {
        return employeeId;
    }

}
