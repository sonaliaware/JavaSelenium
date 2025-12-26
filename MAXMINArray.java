package revision;

public class MAXMINArray {

	public static void main(String[] args)
	{
		// WAP to find the Maximum & Minimum array 
		
		int[]num=new int[4];
		num[0]=566;
		num[1]=146;
		num[2]=256;
		num[3]=945;
		
		int max=num[0];
		int min=num[0];
		
		for(int i=0; i<num.length; i++)
		{
			if(num[i]>max)
			{
				max=num[i];
			}
			if(num[i]<min)	
			{
				min=num[i];
			}
		}
		System.out.println("print max value=" +max);
		System.out.println("print min value=" +min);
	}

}
