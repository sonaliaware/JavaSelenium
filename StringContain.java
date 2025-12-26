package revision;

import java.util.Arrays;


public class StringContain {
	static int CountOfNumeric=0;
	static int Alphabetic=0;
	static int Whitespace=0;
	public static void main(String[] args) {
		// WAP given String contain numbers, alphabet,spaces,Special char,
		
		String input= "NEW E S @ 4 2 2";
		
	char[] i1=	input.toCharArray();// converted into Array 
	
	System.out.println(Arrays.toString(i1)); //Again Array converted into String
	
	for (int i=0; i<input.length(); i++)
	{
		boolean b1=Character.isDigit(i1[i]);
		boolean b2=Character.isAlphabetic(i1[i]);
		boolean b3=Character.isWhitespace(i1[i]);
		if(b1)
		{
			CountOfNumeric++;
		}
		if(b2)
		{
			Alphabetic++;
		}
		if(b3)
		{
			Whitespace++;
		}
			
			
		
	}
	int CountOfSpecialChar=(input.length()-(CountOfNumeric+Alphabetic+Whitespace));
	System.out.println("Count of Numbers ="+CountOfNumeric);
	System.out.println("count of alphabet="+Alphabetic);
	System.out.println("count of Whitespace="+Whitespace);
System.out.println("CountOfSpecialChar ="+CountOfSpecialChar);
	}

}
