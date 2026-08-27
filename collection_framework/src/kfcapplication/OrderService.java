package kfcapplication;



import java.util.ArrayDeque;
import java.util.Deque;

public class OrderService {
	
	Deque<order> allOrders=new ArrayDeque<>();
	void placeOrder(order newOrder) {
		allOrders.offer(newOrder);
	}
	
	void showAllOrders() {
		for(order ord:allOrders)
			System.out.println(ord);
	}
	
	order nextOrder() {
		return allOrders.peek();
		}
	void removeOrder() {
		allOrders.poll();
	}
}
