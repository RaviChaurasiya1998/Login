package Day19;

import java.rmi.AccessException;

public class Exception2 {
	public static void main(String[]args) {
		try {
		System.out.println("Hello");
		int num1=10/0;
		int num[]= {10,20,30};
		System.out.println(num[100]);
		System.out.println("bye");
		System.exit(1);
		}catch (ArithmeticException ex){
			System.out.println("Specific Exception");	
			//System.out.println("bye");
		} catch (Exception e) {
			System.out.println("GENERIC eXCEPTION");
		}
		finally {
			System.out.println("I will always execute");
		}
			
		}
	}


