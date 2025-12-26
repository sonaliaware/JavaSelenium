package revision;

public class Stringreverse {

	public static void main(String[] args) {
		// reverse a String
		
		String a="manual testing industry    ";
		String output=" ";
		
		for(int i=a.length()-1;i>=0; i--)
		{
			char c1=a.charAt(i);
			output=output+c1;
			}
		System.out.println(output);
	}

}
