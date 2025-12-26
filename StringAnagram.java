package revision;

import java.util.Arrays;

public class StringAnagram {

	public static void main(String[] args) {
		// WAP given string is Anagram
		// ear-are, POT-TOP, angle-angel
		
		//steps: we need to convert String into ARRAy - then SOrt it- compair 
		
		
		String A="pot";
		String B="top";

	char[]c1=A.toCharArray();
	char[]c2=B.toCharArray();
	System.out.println("before sorting");
	System.out.println(Arrays.toString(c1));// converted into ARrays
	System.out.println(Arrays.toString(c2));
	
	Arrays.sort(c2);
	Arrays.sort(c1);
	System.out.println("After Sorting");
	System.out.println(Arrays.toString(c1));//Sorted
	System.out.println(Arrays.toString(c2));
	
	if(Arrays.equals(c1, c2))// comapair two arrays
	{
		System.out.println("Anagram");
		
	}
	else
	{
		System.out.println("notAnageam");
	}
	
	
	
	}


		
	}


