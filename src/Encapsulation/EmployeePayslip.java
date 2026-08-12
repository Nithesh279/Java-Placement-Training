package Encapsulation;

public class EmployeePayslip {

    public static void main(String[] args) {

        PaySlip p1 = new PaySlip( 101, "Nithesh", 30000, 5000, 3000, 2000);
        p1.calculateSalary();
        p1.getDetails();
    }
}