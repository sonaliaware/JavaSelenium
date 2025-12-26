package revision;

public class ArrayPresent {

	public static void main(String[] args) {
		// WAP if the given number is present in Array or not
		
		int [] num=new int[4];
		
		num[0]=100;
		num[1]=100;
		num[2]=100;
		num[3]=154;
		
		int numberToCheck=100;
		int CountOfNumber=0;
		for(int i=0; i<num.length; i++)
		{
			if(numberToCheck==num[i])
			{
				System.out.println("print number to check ="+i);
				CountOfNumber++;
			}
		}
		System.out.println(CountOfNumber);
	}

	
	}


