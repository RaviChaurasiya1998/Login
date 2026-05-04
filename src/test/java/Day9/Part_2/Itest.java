package Day9.Part_2;


interface ItestA{
	
	int num1=10;
	void add();
	default void  hello() {
		
		System.out.println("Hello");
	}
}

interface ItestB{
	
	int num1=20;
	void  add();
}


public class Itest implements ItestA,ItestB {

	@Override
	public void add() {
		System.out.println(num1);
		
	}
	
	public void bye() {
		
		
	}
	

}
