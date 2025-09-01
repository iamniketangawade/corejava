package javaPrep;
// Cat ct= (Cat) an;
//		=castingType variable

class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}



public class typeCastingObject2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Rule 1:: conversion is valid or not 
		//The type of  (cat) C and 'an' D must have some relationship(either parent to child or child to parent.)
		//Animal an=new Dog();
		//Cat ct =(Cat) an;
		
		//Dog dg=new Dog();
		//Cat ca=(Cat) dg; 
		//No relation between in (Cat) and 'dg' Invalid as per rule 1
		
		//Rule 2 :: assignment is valid or not
		//'(CAT)'(C) must be either same or child of 'Cat'(A) 
		//Animal at =new Dog();
		//Cat cq=(Cat) at;  //valid as per rule2
		
		//Cat cq=(Dog) cq;   //Invalid as per rule2
		
		//Rule 3:: The underlying object type of 'd' must be either same or child of 'c'
		Animal ac =new Dog();
		Dog cc=(Dog) ac;
	
	}

}
