package revision;

public class SIBIIBPro //SIB-Main Method- IIB - Constructor
{
	static //SIB
	{
		System.out.println("Print 1st SIIB");
		// SIB automatically invoked no need to create object
	}
	static //SIB
	{
		System.out.println("Print 2nd SIIB");
	}
	{
		System.out.println("iib");//iib
	}
	SIBIIBPro()
    {
		System.out.println("Print consctructor1");
	}
	public static void main(String[] args) 
	{
		
		System.out.println("MAIN METHOD");
		SIBIIBPro S1=new SIBIIBPro(); // to invoke IIB need to create object
		
	}

}
