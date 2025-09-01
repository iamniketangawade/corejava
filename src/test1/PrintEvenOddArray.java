package test1;

public class PrintEvenOddArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,2,3,4,5,6,7,8,9};
		int even_num=0;
		int odd_num=0;
		
		for(int i=0;i<=a.length-1;i++) {
			
			if(a[i]%2==0) {
				System.out.println("Number is even number ::"+ a[i]);
			}
			else {
				System.out.println("Number is odd number ::"+ a[i]);
			}
			
		}
	}

}
