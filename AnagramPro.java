package revision;

import java.util.Arrays;

public class AnagramPro {

	public static void main(String[] args) {
		String a="TOP";
		String b="POT";
		
	// Convert into Array
		
    char[] a1=a.toCharArray();
    char[] b1=b.toCharArray();
 // System.out.println( Arrays.toString(a1));// Array
  //System.out.println(Arrays.toString(b1)); //Array
  
Arrays.sort(a1);//sorting of Array
Arrays.sort(b1);

System.out.println(Arrays.toString(a1));
System.out.println(Arrays.toString(b1)); 

if(Arrays.equals(a1, b1))// Compare both string 
{
	System.out.println("String a & b is anagram");
}
else
{
	System.out.println("String a & b are not Anagram");
}
    
	}

}
