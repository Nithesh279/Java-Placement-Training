package collection_framework;
import java.util.*;

class Employee{
	private int empId;
	private String name;
	
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + "]";
	}

	public Employee(int empId, String name) {
		this.empId = empId;
		this.name = name;
	}
	
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
}

public class ArrayListOfObjectExamples {

	public static void main(String[] args) {
		
		List <Employee> allEmployees=new ArrayList<>();
		allEmployees.add(new Employee(101, "Nithesh"));
		allEmployees.add(new Employee(102, "Rohit"));
		allEmployees.add(new Employee(103, "Virat"));
		allEmployees.add(new Employee(104, "Dhoni"));
		
		for(Employee emp:allEmployees) {
			System.out.println(emp);
		}
		

	}

}
