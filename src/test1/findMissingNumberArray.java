package test1;

public class findMissingNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//array should not have duplicates
		//array no need to be stored
		//value should be in range
		int[] a= {1,2,3,4,5};
		
		int sum=0;
		int sum1=0;
				
		for(int i=0;i<=a.length-1;i++) {
			
			sum=sum +a[i];
			
		}
		System.out.println(sum);
		
		
		int length =a.length +1;
		int rangeadd =0;
		for(int i=1;i<=length;i++) {
			rangeadd=rangeadd +i;
		}
		System.out.println(rangeadd);
		
		System.out.println("Missing numbe is ::" +(rangeadd- sum));
		
		
		
		
	}

}
