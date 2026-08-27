package collection_framework;

class Student<T> { //<> -> generic , it accepts multiple datatypes
    private T rollNo; 
    private String name;
    
    public Student(T rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    
    public T getRollNo() {
        return rollNo;
    }
    
    public String getName() {
        return name;
    }
}

public class GenericExample {
    public static void main(String[] args) {
        Student s1 = new Student(104, "Nithesh");
        Student s2=new Student(159,"Vishal");
        System.out.println(s1.getRollNo()+" "+s1.getName());
        System.out.println(s2.getRollNo()+" "+s2.getName());
    }
}