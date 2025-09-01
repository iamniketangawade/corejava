package test1;

public class swapNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=30;
		
		//Logic 2::
		/*
		a=a+b;  //10+30 =40
		b=a-b;	//40-30 =10
		a=a-b; 	//40-10=30
		System.out.println(a + " "+b);
		*/
		
		//Logic 3::
		a=a*b;  //10*30=300
		b=a/b; //300/30 =10
		a=a/b; //300/10 =30
	
		System.out.println(a+ " "+b);
	
	}

}
