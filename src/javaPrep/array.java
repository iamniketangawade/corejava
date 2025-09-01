package javaPrep;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated me thod stub
		
		//apporch 1 
		int[] a= new int[5];
		 a[0] =100;
		 a[1] =200;
		 a[2] =300;
		 a[3] =400;
		 a[4] =500;	
	
		 //apporch 2
		 int b[] = {100,200,300,400,500,600};
		 
		 //find length of array
		 //System.out.println(a.length);
		 //System.out.println(b.length);
		 
		 //read single value from an array.
		 //System.out.println(a[1]);
		 
		 //read multiple value
		 //for(int i=0;i<=a.length-1;i++) {
			// System.out.println(a[i]); 
		// }
	 
		 
		 //enhanced for loop
		 for (int x:a) {
			// System.out.println(x);
		 }
		 
		 int[][] c= new int[2][2];
		 
		 c[0][0]=100;
		 c[0][1]=200;
		 
		 c[1][0]=300;
		 c[1][1]=400;

		 
		 int d[][]= {{1,2}
		 			,{3,4}
				 	,{5,6}};
		 
		 //find size of array|
		 System.out.println("row  ::"+d.length);
		 System.out.println("col ::"+d[0].length);
		 
		 //System.out.println(d[2][1]);
		 /*
		 for(int row=0;row<=d.length-1;row++) {
			 
			 for(int col=0;col<=d[0].length-1;col++)
			 {
				 System.out.print(d[row][col] +" ");
			 }
			 System.out.println();
		 }
		 */
		 
		 for(int arr[]:d) {
			 
			 for(int x:arr) {
				 System.out.print(x + " ");
			 }
			 System.out.println();
		 }
		 
		 


		 
	}

}
