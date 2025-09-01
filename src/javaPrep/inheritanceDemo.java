package javaPrep;

class A {
	int a =100;
	
	void display() {
		System.out.println(a);
	}
}

class B extends A{
int b =200;
	
	void show() {
		System.out.println(b);
	}
	
}
 class C extends A {
	
int c =400;
	
	void display() {
		System.out.println(c);
	}
}

public class inheritanceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 B bo= new B();
		 System.out.println(bo.a +100);
		 bo.display();
		bo.display();
		bo.
		
	}

}
