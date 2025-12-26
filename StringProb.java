package revision;

public class StringProb {

	public static void main(String[] args) {
		// String is converted to array
		// toCharArray [a,b,c,d] Followed indexing 
		// Array Stored homogenous value - same type of Data
		
		String a="Manual";
	char[] c1=a.toCharArray();
	
	for(int i=0;i<=a.length()-1; i++)
	{
		System.out.println(c1[i]);
	}
	
	
	}

}
