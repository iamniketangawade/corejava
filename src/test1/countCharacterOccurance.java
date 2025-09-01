package test1;

public class countCharacterOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "Java Programming java oops";
		
		int length=s.length();
		
		int afterReplacelength =s.replace("a","").length();
		System.out.println(length-afterReplacelength);
		
		/*
		 String s= "Java programming";

		for(int i=0;i<s.charAt(i)-1;i++){
			
			char ch=s.charAt(i);
			int afterCharacterReplace =s.replace(String.valueOf(ch), "").length();
			int len=s.length();
			System.out.println(s.charAt(i) + " :: " + (len -afterCharacterReplace));
		}
		 */
	}

}
