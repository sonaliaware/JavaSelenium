package revision;

import java.util.Arrays;

public class ArrayEqual {

	public static void main(String[] args) {
		// WAP two arrays are equal
		
		int []RollnoA=new int [4];
		RollnoA[0]=26;
		RollnoA[1]=63;
		RollnoA[2]=98;
		RollnoA[3]=46;
	
		int []RollnoB=new int [4];
		RollnoB[0]=26;
		RollnoB[1]=63;
		RollnoB[2]=98;
		RollnoB[3]=46;
		
		if(Arrays.equals(RollnoA,RollnoB))
		{
			System.out.println("Arrays are equal");
		}
		else
		{
			System.out.println("Arrays not equal ");
		}
	}

}
