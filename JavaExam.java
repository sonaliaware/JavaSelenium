package revision;

public class JavaExam {

	public static void main(String[] args)
	{
		
		String a="madam";
		
		String output="";
		
		for (int i=a.length()-1;i>=0;i--)
 	    
		{
			char a1=a.charAt(i);
			output=output+a1;
		}
		System.out.println(output);
		if(a.equals(output))
		{
			System.out.println("String palindrom");
			
		}
		else
		{
			System.out.println("String not palindrom");
		}

	}

}
