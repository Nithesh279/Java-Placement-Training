package collection_framework;

import java.util.*;

class Browser{
	
	Stack<String> history=new Stack<>();
	
	void visit(String url) {
		history.push(url);
	}
	
	void back() {
		if(history.isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}
		history.pop();
	}
	
	String getCurrentpg() {
		if(history.isEmpty()) {
			System.out.println("Stack is empty");
			return null;
		}
		 return history.peek();	
	}
	
	void showAllHistory() {
		if(history.isEmpty()) {
			System.out.println("Stack is empty");
			return;
		}
		ListIterator<String> namesIterator=history.listIterator();
		while(namesIterator.hasNext())
			System.out.println(namesIterator.next());
//		for(String i:history) {
//			System.out.println(i);
//		}
	}
	
	
}
public class BrowserHistoryExample {

	public static void main(String[] args) {
		Browser b1=new Browser();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num of URL:");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			String url=sc.next();
			b1.visit(url);
		}
		System.out.println();
		System.out.println("URL visited");
		System.out.println();
		b1.showAllHistory();
		
		System.out.println();
		System.out.println("Current page");
		System.out.println();
		b1.getCurrentpg();
		
		System.out.println();
		System.out.println("After pop");
		System.out.println();
		b1.back();
		b1.showAllHistory();
		

		
		
		
		
	}

}
