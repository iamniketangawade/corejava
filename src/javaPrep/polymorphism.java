package javaPrep;

public class polymorphism {

	void m1(int a, double b) {
		System.out.println("Addtion :" +(a+b));
	}
	
	void m1(int a, int b) {
		System.out.println("Addtion :" +(a+b));
	}
	void m1(int a, int b,int c) {
		System.out.println("Addtion :" +(a+b+c));
	}
	
	 double width,height,depth;
	polymorphism() {
		/*width=0;
		height=0;
		depth=0;
		*/
		width=height=depth=0;	
	}
	
	polymorphism(double w,double h,double d){
		width=w;
		height=h;
		depth=d;
	}
	polymorphism(double len){
		width=height=depth=len;	
		
	}
	
	double volume(){
		return(width*height*depth);
	}
	
	
}
