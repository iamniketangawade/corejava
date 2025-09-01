package javaPrep;

class parent{
	String name ="john";
	
	void m1(){
		System.out.println("This is m1 from parent");
	}
}
class child extends parent
{
 int id =101;
 
 void m2() {
	 System.out.println("this is m2 from child");
 }
}


public class typeCastingObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		child ch=new child();
		System.out.println(ch.name);  //Parent 
		ch.m1();
		System.out.println(ch.id);  //child
		ch.m2();
		
		
		parent p=new child();   //Upcasting
		System.out.println(p.name); //Parent 
		p.m1();
		
		//we cannot access the child.
		//System.out.println(p.id);
		*/
		
		parent p=new parent();
		child c=(child)p;
		System.out.println(c.name);
		System.out.println(c.id);
		c.m1();
		c.m2();
	
	}

}
