package revision;

import java.util.Scanner;

public class RuntimeException {

	public static void main(String[] args)
	{
		try
		{
		Scanner s1=new Scanner (System.in);
		System.out.println("Please enter the value of Array");
		int a1[]=new int[s1.nextInt()];
		}
		catch(NegativeArraySizeException c1)
		{
			System.out.println("Eception Handle");
		}
		
		

	}

}
