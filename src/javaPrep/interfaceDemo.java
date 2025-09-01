package javaPrep;

interface shape{
	int lenght =10;  //final & static
	int width=20; //final & static
	
	void circle(); //abstract method
	
	
	default void square() {    
		System.out.println("This is square....");
	}
	static void rectangle(){
		System.out.println("This is rectangel....");
	}
}




public class interfaceDemo implements shape {
	public void circle () {
		System.out.println("this is circle -abstract method..");
	}
	
	void triangle() {
		System.out.println("This is triangle...");
	}
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Scenario ::1 
		interfaceDemo it = new interfaceDemo();
		it.circle();
		it.square();
		shape.rectangle(); //static method can directly access from interface 
		it.triangle();
		System.out.println(it.lenght * it.width);
		
		//Scenario ::2 
		
		shape sh =new interfaceDemo();
		shape.rectangle();  //static method
		sh.circle();   //abstract method 
		sh.square();	//default method
		
		//sh.triangle(); // class method cannot access by interface.
	}

	

}
