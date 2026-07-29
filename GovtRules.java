package EmployeeBenefitSystem.EmpBenefitSystem;

public interface GovtRules {
    double CalculateEmployeePF(double basicSalary);
    String GetLeaveDetails();
    double CalculateGratuityAmount(float yearsOfService, double basicSalary);

}
