import java.util.Scanner;

import entity.Product;
import exception.ProductNotFoundExcetion;
import service.ProductServiceImpl;

public class ProductInventorySystem {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		ProductServiceImpl service=new ProductServiceImpl();
		int choice=0;
		do {
			System.out.println("1.Show all products    2.Search Product    3.Add Product    5.Exit");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				for(Product pro: service.getAllProducts())
					System.out.println(pro);
				break;
			
			case 2:
				System.out.println("Type prod Id");
				int proId=sc.nextInt();
				try {
					service.searchProduct(proId);
				} catch (ProductNotFoundExcetion e) {
					
					e.printStackTrace();
				}
				break;
			
			case 3:
				System.out.println("Type product id ,name ,category ,price ,stock available");
				int id=sc.nextInt();
				String name=sc.next();
				String category=sc.next();
				float price=sc.nextFloat();
				int stock=sc.nextInt();
				
				service.addNewProduct(new Product(id,name,category,price,stock));
				for(Product pro: service.getAllProducts())
					System.out.println(pro);
				break;
				
			}
		}
		while(choice!=5);
			
		
	}

}
