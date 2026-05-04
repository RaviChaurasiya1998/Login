package Day7;

public class Program2_MethodOverloding {
	
	static void sum() {
		System.out.println(10);
	}
	static void sum(int a,double d) {
		System.out.println(a+d);
	}
	
	static void sum(int x ,float y) {
		
		System.out.println(x+y);
	}

	
	public static void main (String[] args) {
		
		sum();
		sum(6, 8);
		sum(8, 5.67);
	
	}

}
