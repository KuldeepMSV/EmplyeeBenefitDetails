package EmployeeBenefitSystem.EmpBenefitSystem;

public class employeeBenefitSystem {
    public static void main(String[] args) {
        TCS tcsEmployee = new TCS(101, "OM", "Analyst", "Software Engineer", 50000);
        Accenture accentureEmployee = new Accenture(102, "Hardik", "Analyst", "Software Engineer", 60000);

        System.out.println("===========TCS Employee Details===========");
        tcsEmployee.displayEmployeeInfo();
        System.out.println("Employee PF :" + tcsEmployee.CalculateEmployeePF(tcsEmployee.getBasicSalary()));
        System.out.println("Employer PF :" + tcsEmployee.CalculateEmployerPF(tcsEmployee.getBasicSalary()));
        System.out.println("Employer Pension Fund :" + tcsEmployee.EmployerPensionFund(tcsEmployee.getBasicSalary()));
        System.out.println("Leave Details :" + tcsEmployee.GetLeaveDetails());
        System.out.println("Gratuity Amount :" + tcsEmployee.CalculateGratuityAmount(15, tcsEmployee.getBasicSalary()));

        System.out.println();

        System.out.println("===========Accenture Employee Details===========");
        accentureEmployee.displayEmployeeInfo();
        System.out.println("Employee PF :" + accentureEmployee.CalculateEmployeePF(accentureEmployee.getBasicSalary()));
        System.out.println("Employer PF :" + accentureEmployee.CalculateEmployerPF(accentureEmployee.getBasicSalary()));
        System.out.println("Leave Details :" + accentureEmployee.GetLeaveDetails());
        System.out.println("Gratuity Amount :" + accentureEmployee.CalculateGratuityAmount(15, accentureEmployee.getBasicSalary()));
    }
}
