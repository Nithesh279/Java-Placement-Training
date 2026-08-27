package service;
import java.util.*;

import entity.Product;
import exception.ProductNotFoundExcetion;

public interface ProductService {
	
	List <Product> getAllProducts();
	
	void searchProduct(int proId) throws ProductNotFoundExcetion;
	
	void addNewProduct(Product newPro);
	
	void updateStock(int proId);
	
	void deleteProduct(int proId);
	
	
}
