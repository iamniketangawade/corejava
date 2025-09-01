package javaPrep;

// Upcasting - converting value from smaller -->large
 	//int -->long
	//float -->double


//Downcasting -converting -converting value form larger-->smaller
	//long -->int
	//double -->float

public class typeCastingConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//upcasting -automatic  ---smaller to larger
		
		int intvalue =100;
		long longvalue =intvalue;
		System.out.println(longvalue);

		float floatvalue =10.5f;
		double doublevalue =floatvalue;
		System.out.println(doublevalue);
		
		//Downcasting -manually   --larger to smaller
		
		long dlongvalue =10000;
		int dintvalue =(int) dlongvalue;
		System.out.println(dintvalue);
		
		double ddouble =125.555;
		float dfloat =(float)ddouble;
		System.out.println(dfloat);
	}

}
