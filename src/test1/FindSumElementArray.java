package test1;

public class FindSumElementArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[]a = {5,2,7,9,6};
		int sum=0;
		
		for(int i=0;i<=a.length-1;i++) {
			
			sum=sum+a[i];
		}
		System.out.println(sum);
		
		//Apporch 2::
		/*
		for(int b: a) {
			sum =sum+b;
		}
		System.out.println(sum);
		*/
	}

}
