package test1;

import java.util.HashSet;

public class arrayDuplicateElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a[] = {"Java","C","Python","E","C"};
		/*
		String check=a[0];
		boolean flag =false;
		for(int i=0;i<=a.length-1;i++) {
			
			for(int j=i+1;j<=a.length-1;j++) {
				
				if(a[i]==a[j]) {
					System.out.println(a[i]);
					flag=true;
				}
			}
		}
		if(flag==false) {
			System.out.println("no duplicate element");
		}
		*/
		
		//Approach 2 ::
		HashSet<String> lang =new HashSet<String>();
		boolean flag=false;
		for(String l :a) {
			
			if(lang.add(l)==false) {
				System.out.println("found duplicate  ::" + l);
				flag=true;
			}
		
		}
		if(flag==false) {
			System.out.println("Not found duplicates");
		}
		
	}

}
