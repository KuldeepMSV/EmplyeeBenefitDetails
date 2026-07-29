package EmployeeBenefitSystem.EmpBenefitSystem;

public class EmployeeInfo {
    private int empID;
    private String name;
    private String department;
    private String designation;
    private double basicSalary;

    public EmployeeInfo(int empID, String name, String department, String designation, double basicSalary) {
        this.empID = empID;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
    }

    public int getEmpID() {
        return empID;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void displayEmployeeInfo() {
        System.out.println("Employee ID: " + empID);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Basic Salary: " + basicSalary);
    }
    

}
