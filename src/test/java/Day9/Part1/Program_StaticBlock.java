package Day9.Part1;


class Employee{
	
	static {
		
		System.out.println("Employeeb class called ");
	}
	
	int num;
	
	public Employee() {
		
		System.out.println("Constacter in called ");
	}
	
	
}

public class Program_StaticBlock {
public static void main(String[]args) {
	Employee obj=new Employee();
}
}
