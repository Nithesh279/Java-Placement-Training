package Encapsulation;

public class PaySlip {

    private int employeeId;
    private String employeeName;
    private float basicSalary;
    private float hra;
    private float allowance;
    private float deduction;
    private float grossSalary;
    private float netSalary;

    public PaySlip(int employeeId, String employeeName, float basicSalary, float hra, float allowance, float deduction) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.allowance = allowance;
        this.deduction = deduction;
    }

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public float getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(float basicSalary) {
		this.basicSalary = basicSalary;
	}

	public float getHra() {
		return hra;
	}

	public void setHra(float hra) {
		this.hra = hra;
	}

	public float getAllowance() {
		return allowance;
	}

	public void setAllowance(float allowance) {
		this.allowance = allowance;
	}

	public float getDeduction() {
		return deduction;
	}

	public void setDeduction(float deduction) {
		this.deduction = deduction;
	}

	public float getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(float grossSalary) {
		this.grossSalary = grossSalary;
	}

	public float getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(float netSalary) {
		this.netSalary = netSalary;
	}
	void calculateSalary() {

	        grossSalary = basicSalary + hra + allowance;
	        netSalary = grossSalary - deduction;
	    }

	void getDetails() {

	        System.out.println("Employee ID: " + employeeId);
	        System.out.println("Employee Name: " + employeeName);
	        System.out.println("Basic Salary: " + basicSalary);
	        System.out.println("HRA: " + hra);
	        System.out.println("Allowance: " + allowance);
	        System.out.println("Deduction: " + deduction);
	        System.out.println("Gross Salary: " + grossSalary);
	        System.out.println("Net Salary: " + netSalary);
	    }
	}
