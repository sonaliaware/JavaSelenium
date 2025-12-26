package revision;

import java.util.Arrays;

public class Arrayas {

	public static void main(String[] args) {
		// Accending order 
		
		int num[]=new int[5];
		
	num[0]=18;
	num[1]=227;
	num[2]=67;
	num[3]=44;
	num[4]=20;
	
	for(int i=0;i<num.length;i++)
	{
		for(int j=i+1; j<num.length; j++)
		{
			if(num[j]>num[i])
			{
				int x=num[j];
				num[j]=num[i];
				num[i]=x;
			}
		}
	}
System.out.println(Arrays.toString(num));
	}

}
