/*
 * in this part of program we will create a abstract class 
person and get his/ her information 
 */
package cit239spring2020AbdiAberaBrainMarcelo.domain;

/**
 *
 * @author marce
 */
public abstract class Person {
    
    EmployeeName  name;
    EmployeeAddress address;
    BirthDay birthday;
    
    //  add name to the constructor
    
    Person (EmployeeName  name){
        this.name=name;
    }
    
    // get the employee name
    public EmployeeName getEmployeeName () {
    return name;
    }
    
    // create and get a id for employee
    
    public abstract void setId(int id);
    
    public abstract int getId();

    
}
        

   
