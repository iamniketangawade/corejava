package test1;

public class arrayMaxMin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int a[] = {50,30,40,400,5};
		int max=a[0];
		int min=a[0];
		for(int i=1;i<=a.length-1;i++) {
			
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
			
		}
		System.out.println(max);
		System.out.println(min);
	}

}
