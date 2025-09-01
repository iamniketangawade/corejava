package javaPrep;

public class employeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//employee emp1=new employee(); // object
		//emp1.m1();
		
		//String a= emp1.m2();
		//System.out.println(a);
		
		//emp1.m3("Niketan");
	
		//String city=emp1.m4("Mumbai");
		//System.out.println(city);
		
		//employee student =new employee();
		// 1.Object reference variable to store data.

		//student.sid=101;
		//student.name="Nike";
		//student.grade='A';
		
		//student.printStundentData();
		//student.setStudentData(103, "henna ", 'A');
		//student.printStundentData();
		
		//3.constructor
		//employee emp2 =new employee(104, "Shyam", 'B');
			//emp2.printStundentData();
		
			employee cd= new employee(10,20);
			//cd.sum();
			
			polymorphism po=new polymorphism(10.5,10.5,10.5);
			//System.out.println(po.volume());
			
			encapsulation en =new encapsulation();
			en.setAccno(101);
			System.out.println(en.getAccno());
			
			System.out.println(staticDemo.s.length());
			
			
	}
}
