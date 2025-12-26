package revision;

import java.util.Arrays;

public class StringArray {

	public static void main(String[] args) {
		// create an Array having index 5
		
		int[] rollno=new int[4];
		//Datatype[] variable=new datatype[Size]
		
		rollno[0]=13;
		rollno[1]=30;
		rollno[2]=45;
		rollno[3]=69;
		
	String []name=new String[4];
	//Datatype[] variable=new datatype[Size]
	
	name[0]="Ram";
	name[1]="Sham";
	name[2]="Kavya";
	name[3]="Manu";
		
		
		for(int i=0; i<rollno.length; i++)
		{
			System.out.println("value at index position ="+ i+" " +rollno[i]);
			System.out.println("value at index position ="+ i+" " +name[i]);
		}
		System.out.println(Arrays.toString(rollno));// write a array
		System.out.println(Arrays.toString(name));
	}

}