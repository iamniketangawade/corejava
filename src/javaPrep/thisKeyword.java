package javaPrep;

public class thisKeyword {
		
	int a,b =10; //class variables/instance variables
	
	thisKeyword(int a ,int b){
		this.a=a;
		this.b=b;
	}
	void display() {
		System.out.println(a+b);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		thisKeyword th=new thisKeyword(40,40);
		th.display();
	}

}
