package revision;

public class StringPalimdrone {

	public static void main(String[] args) {
		// Write program on Palindrome
		//mom, pap, radar, madam, 
		
		String input= "radar";
		String output= "";
		
		for(int i=input.length()-1; i>=0; i--)
		{
			char c1=input.charAt(i);
			output=output+c1;
	}
		System.out.println("output is =" +output);
	
		if (input.equals(output)==true)
		{
			System.out.println("it is a palindrome");
		}
		else
		{
			System.out.println("it is not a palindrome");
		}
	}

}
