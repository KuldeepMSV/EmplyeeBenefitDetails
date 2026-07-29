package EmployeeBenefitSystem.EmpBenefitSystem;

public class TCS extends EmployeeInfo implements GovtRules{

    public TCS(int empID, String name, String department, String designation, double basicSalary) {
        super(empID, name, department, designation, basicSalary);
    }

    @Override
    public double CalculateEmployeePF(double basicSalary) {
        return basicSalary * 0.12;
    }

    public double CalculateEmployerPF(double basicSalary) {
        return basicSalary * 0.0833;
    }

    public double EmployerPensionFund (double basicSalary) {
        return basicSalary * 0.0367;
    }

    @Override
    public String GetLeaveDetails() {
        return "casual leave: 1 day per month, \nSick leave: 12 days per year, \n PL: 10 days per year";
    }

    @Override
    public double CalculateGratuityAmount(float yearsOfService, double basicSalary) {
        if(yearsOfService >= 20){
            return (3 * basicSalary);
        }
        else if(yearsOfService >= 10){
            return (2 * basicSalary);
        }
        else if(yearsOfService >= 5){
            return (1 * basicSalary);
        }
        return 0;
    }

}
