package Day_9;

class Parent {
	
	String house;
}
class ChalidA extends Parent{
	String car;
	
	
}

class Grandchild extends ChalidA{
	
	String bicycle;
	void print() {
		
		System.out.println(this.house);
		System.out.println(this.car);
		System.out.println(this.bicycle);
	}
}


public class Multilable_Inharitance {
	public static void main(String[]args) {
		
		
		
		Grandchild obj=new Grandchild();
		
		obj.house="3bhk";
		obj.car="Creata";
		obj.bicycle="hero";
		obj.print();
		
		
		
	}

}
