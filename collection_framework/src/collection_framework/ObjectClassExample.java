package collection_framework;

class  Student1{
	int rollNo;
	String name;
	String dept;
	
	public Student1(int rollNo,String name,String dept) {
		this.rollNo=rollNo;
		this.name=name;
		this.dept=dept;
	}
	
	@Override
	public String toString() {
		return "Student1 [rollNo=" + rollNo + ", name=" + name + ", dept=" + dept + "]";
	}

	void getDetails() {
		System.out.println(rollNo+" "+name+" "+dept);
	}
}

public class ObjectClassExample {
	public static void main(String[] args) {
		
		Student1 s1=new Student1(101,"Nithesh" , "IT");
		System.out.println(s1);
		s1.getDetails();
		System.out.println(s1.getClass());
		System.out.println(s1.hashCode());
		System.out.println(s1.toString());
		
	}
}
