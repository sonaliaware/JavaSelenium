package revision;

import java.util.Arrays;

public class ArraySort {

	public static void main(String[] args)
	{
		//WAP ARRAY WITHOUT USING PREDEFINED VALUE
		
		int []num=new int[4];
		num[0]=96;
		num[1]=462;
		num[2]=976;
		num[3]=66;
		
		for(int i=0; i<num.length; i++)
		{
			for(int j=i+1;j<num.length; j++)
			{
				if(num[i]<num[j])
				{
					int a=num[i];
					num[i]=num[j];
					num[j]=a;
				}
			}
		}
          System.out.println(Arrays.toString(num));
	}

}
