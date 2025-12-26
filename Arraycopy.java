package revision;

import java.util.Arrays;

public class Arraycopy {

	public static void main(String[] args) {
		// WAP copy array into another array in reverse manner
		
		int rollnoA[]=new int[3];
		
		rollnoA[0]=26;    //rollnoB[2]=39
		rollnoA[1]=13;    //rollnoB[1]=13
		rollnoA[2]=39;  //rollnoB[0]=26
		
		int rollnoB[]=new int[3];
		
		for(int i=0,j=(rollnoA.length-1); i<rollnoA.length; i++,j--)
		{
			rollnoB[j]=rollnoA[i];
		}
	 System.out.println("Write a input Array =");
     System.out.println(Arrays.toString(rollnoA));
     System.out.println("Write a output Array =");
     System.out.println(Arrays.toString(rollnoB));	
		
	}

}
