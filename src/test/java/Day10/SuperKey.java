package Day10;

class TestA{
	
	int numA;
	void bye() {
		
	}	
	TestA(int numA){
		this.numA=numA;
		System.out.println("Parent class");
	}
	
}

class Next extends TestA{
	
	
	Next(int numA) {
		super(numA);
		// TODO Auto-generated constructor stub
	}
	int numB;
	
	void TestB(int numA,int numB){
		
	}
	void Host() {
		
		System.out.println(super.num);
	}
}





public class SuperKey {
	
	public static void main(String[]args) {
		
		
		
		
	}

}
