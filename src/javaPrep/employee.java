package javaPrep;

public class employee {
	
	//Variables
	int empid=1;
	String empname;
	String oragnasitionName ="MIT";
	int salary;
	
	//Methods;
	void display( ){
		System.out.println(empid+ " "+ empname+" "+oragnasitionName+" "+salary);
		
	}
	
	//no para --> no return value.
	 void m1(){
		System.out.println("Hello");
	}
	 
	 //no para --> return value
	 
	String m2() {
		
		return("Hello world");
	}
	
	//takes parameter -->No return value
	void m3(String name){
		System.out.println("Employee Name ::" +name);
	}
	
	//take para --return value;
	String m4(String city) {
		
		return("City : " +city);
	}
	
	int sid;
	String name;
	char grade;
	
	void printStundentData() {
		System.out.println(sid+" "+name+" "+grade);
	}
	void setStudentData(int id,String fname, char fgrade) {
		sid=id;
		name=fname;
		grade=fgrade;
	}
	
	//Using constructorl
	employee(int aid,String aname,char agrade){
		sid=aid;
		name=aname;
		grade=agrade;
		//cannot return any value.
	}
	int x,y;
	//Default constructor
	 employee() {
		 x=100;
		 y=200;
	}
	 //Parameter constructor
	 employee(int a,int b) {
		 x=a;
		 y=b;
	}
	 void sum() {
		 System.out.println(x+y);
	 }
		


}
