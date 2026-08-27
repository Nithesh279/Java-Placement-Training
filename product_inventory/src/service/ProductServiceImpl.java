package service;

import java.util.*;

import entity.Product;
import exception.ProductNotFoundExcetion;

public class ProductServiceImpl implements ProductService{
	
	List<Product> allProducts = new ArrayList<>(
			List.of(new Product(101, "Bat", "Sports", 7499.00f, 50),
					new Product(102, "Laptop", "Electronics", 50000, 100),
					new Product(103,"Lays","Snacks",10,1000)));

	public List<Product> getAllProducts() {
		
		return allProducts;
	}

	public void searchProduct(int proId) throws ProductNotFoundExcetion {
		
		for(Product pro:allProducts) {
			if(pro.getProId()==proId) {
				System.out.println(pro);
				return;
			}
		}
		throw new ProductNotFoundExcetion("Product not found");
		
		
	}

	public void addNewProduct(Product newPro) {
		allProducts.add(newPro);
	}

	
	public void updateStock(int proId) {
		
		
		
		
	}


	public void deleteProduct(int proId) {
		
		
	}

}
