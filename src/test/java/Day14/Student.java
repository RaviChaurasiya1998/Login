package Day14;

import java.util.ArrayList;

public class Student {
	
	
	int RollNo;
	String Name;  
	
	Student(int RollNo, String Name){
		
		this.RollNo=RollNo;
		this.Name=Name;
	}
	
	public static void main(String[]args) {
		
		ArrayList<Student>list = new ArrayList<Student>();
		list.add( new Student(101, "Rahul"));
		list.add( new Student(102, "Ravi"));;
	    list.add( new Student(102, "Mohan"));
	    
	for(Student s:list) {
		System.out.println(s.Name+ " " +s.RollNo);
	
			
			
		}
		
		
		
		
		
	
		
		
	}

}
