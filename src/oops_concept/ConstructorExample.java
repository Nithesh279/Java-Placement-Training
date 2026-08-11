package oops_concept;

class Employeee{
	int empId;
	String empName;
	String gender;
	
	Employeee(){
		System.out.println("Constructor"); // noArgument Constructor
	}
	
	Employeee(int empId,String empName,String gender){ // parameterized constructor
		this.empId=empId;
		this.empName=empName;
		this.gender=gender;
	}
	
	void getDetails() {
		System.out.println(this.empId+" "+this.empName+" "+this.gender);
	}
}

public class ConstructorExample {

	public static void main(String[] args) {
	Employeee e1=new Employeee(27,"Nithesh","Male");
	//System.out.println(e1.empId+" "+e1.empName+" "+e1.gender);
	e1.getDetails();
	Employeee e2=new Employeee();
	e2.getDetails();// inga value edhum pass panala so 0 null null

}
} 