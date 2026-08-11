package oops_concept;

class StudentReportCard{
	int rno;
	String name;
	int m1;
	int m2;
	int m3;
	int m4;
	int m5;
	int total;
	float avg;
	String grade;
	
	StudentReportCard(int rno,String name,int m1,int m2,int m3,int m4,int m5){
		this.rno=rno;
		this.name=name;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
		this.m4=m4;
		this.m5=m5;
		
	}
	
	void calcResult() {
		total=m1+m2+m3+m4+m5;
		avg=total/5;
		   if (avg >= 90) {
	            grade = "A";
	        } else if (avg >= 80) {
	            grade = "B";
	        } else if (avg >= 70) {
	            grade = "C";
	        } else if (avg >= 60) {
	            grade = "D";
	        } else {
	            grade = "F";
	        }
		
	}
	
	void getDetails() {
		System.out.println(this.rno+" "+this.name+" "+this.total+" "+this.avg+" "+this.grade);
		
	}
	
}

public class StudentReportCardSystem {

	public static void main(String[] args) {
		StudentReportCard s1=new StudentReportCard(104,"Nithesh",90,98,88,93,95);
		StudentReportCard s2=new StudentReportCard(159,"Vishal",97,90,85,81,87);
		StudentReportCard s3=new StudentReportCard(111,"Hari",99,88,86,99,95);
		s1.calcResult();
		s1.grade="B";
		s1.getDetails();
		s2.calcResult();
		s2.getDetails();
		s3.calcResult();
		s3.getDetails();
	}

}
