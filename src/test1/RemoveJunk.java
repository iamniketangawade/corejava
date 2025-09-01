package test1;

public class RemoveJunk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s=" !@%#^$&hello";

		System.out.println(s.replaceAll("[^a-zA-Z]",""));
	}

}
