package javaPrep;

public class staticDemo {

	static int a =10;
	int b=10;
	static String s="welcome";
	
	out
	
	static void m1() {
		System.out.println("static method");
	}
	
	void m2() {
		System.out.println("This is non static method");
	}
	
	void m3() {
		System.out.println(a);
		m1();
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		//m1();
		staticDemo sc= new staticDemo();
		sc.m3();
		
		System.out.println(s.length());
		
		
		
	}

}
