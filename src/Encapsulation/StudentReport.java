package Encapsulation;

public class StudentReport {

	public static void main(String[] args) {
		ReportCard r1=new ReportCard(104,"Nithesh",98,90,88,97,92);
//		r1.setRno(104);
//		r1.setName("Nithesh");
//		r1.setM1(98);
//		r1.setM2(90);
//		r1.setM3(88);
//		r1.setM4(97);
//		r1.setM5(92);
		
		r1.calcResult();
		
		r1.getDetails();
	}

}
