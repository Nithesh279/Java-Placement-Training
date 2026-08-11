package oops_concept;
class Student{
	int rollnum;
	String name;
	int age;
	String gender;
	
	void setValues(int rollnum,String name,int age,String gender) {
		this.rollnum=rollnum;
		this.name=name;
		this.age=age;
		this.gender=gender;
		
	}
}

public class SchoolSystem {

	public static void main(String[] args) {
		Student s1=new Student();
//		s1.rollnum=104;
//		s1.name="Nithesh";
//		s1.age=19;
//		s1.gender="Male";
		s1.setValues(104, "Nithesh",19,"Male");
		System.out.println(s1.rollnum + " " + s1.name+ " "+s1.age+" "+s1.gender);
	

	}

}
