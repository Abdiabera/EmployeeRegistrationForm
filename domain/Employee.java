/*, 
 *
 */
package cit239spring2020AbdiAberaBrainMarcelo.domain;

import java.util.ArrayList;

/**
 *
 * @author marce
 */
public class Employee extends Person {

    private int employeeid;
    private String employeeemail;
    private int phone;

    private ArrayList information;
    private ArrayList dates;

    public Employee(EmployeeName name) {
        super(name);
    }

    public void setId(int id) {
        this.employeeid = id;
    }

    // get the id
    public int getId() {
        return employeeid;
    }

    public void add(Employee employee) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int indexOf(Employee employee) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
