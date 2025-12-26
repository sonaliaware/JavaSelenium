package revision;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRuntime {

	public static void main(String[] args) {
		// WAP to accept the value of Array RunTime
		
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the value of array at position");
		
		int rollno[]= new int[s1.nextInt()];
		
		for(int i=0; i<rollno.length;i++)
		{
			rollno[i]=s1.nextInt();
		}
		
		System.out.println(Arrays.toString(rollno));
	}

}
