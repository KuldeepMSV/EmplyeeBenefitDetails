package EmployeeBenefitSystem.EmpBenefitSystem;

public class Accenture extends EmployeeInfo implements GovtRules{

    public Accenture(int empID, String name, String department, String designation, double basicSalary) {
        super(empID, name, department, designation, basicSalary);
    }

    @Override
    public double CalculateEmployeePF(double basicSalary) {
        return basicSalary * 0.12;
    }

    public double CalculateEmployerPF(double basicSalary) {
        return basicSalary * 0.12;
    }

    @Override
    public String GetLeaveDetails() {
        return "casual leave: 2 day per month, \nSick leave: 5 days per year, \n PL: 5 days per year";
    }

    @Override
    public double CalculateGratuityAmount(float yearsOfService, double basicSalary) {
        return 0;
    }

}
