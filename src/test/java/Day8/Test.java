package Day8;

public class Test {
	public static void main(String[]args) {
		
		Employee emp1=new Employee("Ravi",101,500);
		emp1.Display();
		Employee emp2=new Employee("Mohan",102,4000);
		emp2.Emp_Id=102;
		emp2.Emp_Name="Mohan";
		emp2.Emp_salary=4000;
		emp2.Display();
}
}