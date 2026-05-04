package Day8;

public class Employee {
String Emp_Name;
int Emp_Id;
int Emp_salary;

 Employee() {

}

 Employee(String emp_name1,int emp_Id1,int emp_salary1){
	 
	 
	Emp_Name=emp_name1;
	Emp_Id=emp_Id1;
	Emp_salary=emp_salary1;
	
 }
 
 void Display(){
	 
	 System.out.println("EmployeeName "+Emp_Name);
	 System.out.println("EmployeeID " +Emp_Id);
	 System.out.println("EmployeeSalary "+Emp_salary);
	 
 }
}