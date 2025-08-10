/*
 * in this part the goal is to save the employee in the file 
for that we will use the binary data
.dat.. we will use the java.io to import the package
 */
package cit239spring2020AbdiBrainMarcelo.fao;



import cit239spring2020AbdiBrainMarcelo.domain.Person;
import cit239spring2020AbdiBrainMarcelo.domain.EmployeeName;
import cit239spring2020AbdiBrainMarcelo.domain.Employee;


import java.io.*;

/**
 *
 * @author marce
 */
public class AddEmployeeFao {
    Person employee;
    
    // the constructor addemployeeFoo will receive the Person type employee

    public AddEmployeeFao(Person employee) {
        this.employee=employee;
        
    }
    
    // add the employee data into the file
    /* we will use the try catch to se if we have already the file  */

    public void add() {
        // create output stream to the file 
        
        try (
            DataOutputStream employeeFile = 
                    new DataOutputStream(new FileOutputStream("EmployeeInf.dat", true));
        ) {
            // Output student info to file
            employeeFile.writeInt(employee.getId());
            employeeFile.writeUTF(employee.getEmployeeName().getfirstName());
            employeeFile.writeUTF(employee.getEmployeeName().getlastName());
        }
        catch (IOException ex){
            
        }
    }  
    }
        
    

