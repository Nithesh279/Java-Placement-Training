package oops_concept;

class Shirt{
	int productId;
	String proName;
	float price;
}

public class ClassAndObjectExample {
	
	public static void main(String[] args) {
		
	Shirt s1=new Shirt(); // object creation
	s1.productId=104; // assigning values to instance variable
	s1.proName="Indian Garage";
	s1.price=449.00f;
	Shirt s2=new Shirt();
	Shirt s3=null;
	
	}

}
// new keyword only creates the memory
// oru value ila nu solraku null value. 
