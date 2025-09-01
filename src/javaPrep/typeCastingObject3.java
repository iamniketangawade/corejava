package javaPrep;

//A b=(C) d
public class typeCastingObject3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Ex 1:
		Object o= new String("Welcome");
		StringBuffer sb =(StringBuffer) o; //Rule 1 pass,Rule 2 pass ,Rule 3 failed.
	
		//Ex 2: 
		String s= new String("Welcome");
		//

	}

}
