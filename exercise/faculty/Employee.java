package exercise.faculty;

import java.util.Date;

public class Employee extends Person {
    private String office;
    private double salary;
    private Date dateHired;

    public Employee() {
        super();
    }

    public Employee(String name, String address, String phoneNumber, String emailAddress, String office, double salary) {
        super(name, address, phoneNumber, emailAddress);
        this.office = office;
        this.salary = salary;
    }

       //   Getters and setters
        public String getOffice() { return office; }
        public void setOffice(String office) { this.office = office; }
        public double getSalary() { return salary; }
        public void setSalary(double salary) { this.salary = salary; }
        public Date getDateHired() { return dateHired; }

        
    @Override
    public String toString() {
        return "Employee: " + getName();
    }
}
