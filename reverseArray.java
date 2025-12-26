package revision;

import java.lang.reflect.Array;
import java.util.Arrays;

public class reverseArray {

	public static void main(String[] args) {
		// WAP to copy a 1 array into another Array
		
		int rollnoA[] =new int[4];
		//datatype []variable=new datatype[size]
		
		rollnoA[0]=35;
		rollnoA[1]=12;
		rollnoA[2]=69;
		rollnoA[3]=75;
		
		int rollnoB[]=new int[4];
		//datatype []variable=new datatype[size]
		
		for(int i=0;i<rollnoB.length; i++)
		{
			rollnoB[i]=rollnoA[i];
		}
		System.out.println(Arrays.toString(rollnoA));
		System.out.println(Arrays.toString(rollnoB));
		
	}
	
		
} 