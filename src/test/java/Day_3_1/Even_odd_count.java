package Day_3_1;

public class Even_odd_count {
	
	public static void main(String[]args) {
		int num=123005;
		int EvenNumber=0;
		int OddNumber =0;
		
		while(num>0) {
			int digit =num%10;
			
			if(digit%2==0) 
				
				EvenNumber++;
			
			else
				
				OddNumber++;
			
			num=num/10;
				
			
			
		}
		System.out.println("Even number count " +EvenNumber);
		System.out.println("Odd number count " +OddNumber);
	}
}
