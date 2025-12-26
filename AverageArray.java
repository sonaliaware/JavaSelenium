package revision;

public class AverageArray {

	public static void main(String[] args) {
		// Find the average of Array
		
		int rollnoA[]=new int[4];
		rollnoA[0]=56;
		rollnoA[1]=56;
		rollnoA[2]=56;
		rollnoA[3]=56;
		
		double sum=0;
		for(int i=0; i<rollnoA.length; i++)
		
		{
			sum=sum+rollnoA[i];
		}
		System.out.println("total sum ="+sum);
		double average=sum/rollnoA.length;
		System.out.println("average ="+average);
	}

}
