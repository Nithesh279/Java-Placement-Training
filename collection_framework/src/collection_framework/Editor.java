package collection_framework;
import java.util.*;

class TextEditor{
	Stack<String> history=new Stack<>();
	String currentText="";
	void type(String str) {
		history.push(currentText);
		currentText=currentText+str;
	}
	void undo() {
		if(history.isEmpty()) {
			System.out.println("Empty");
			return;
		}
		currentText=history.pop();
	}
	void show() {
		System.out.println(currentText);
	}
}

public class Editor {

	public static void main(String[] args) {
		
		TextEditor obj=new TextEditor();
		obj.type("hi");
		obj.type("Hello");
		obj.type("How");
		obj.type("Are");
		obj.type("You");
		obj.show();
		obj.undo();
		obj.show();
	}

}
