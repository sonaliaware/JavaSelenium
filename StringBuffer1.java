package revision;

public class StringBuffer1 {

	public static void main(String[] args) {
		// WAP in StringBuffer Method
		
		StringBuffer s1=new StringBuffer("Automation");
		System.out.println(s1.append(" Testing")); // Append method
		
		StringBuffer S1=new StringBuffer("Monday, Thuersday");
	System.out.println(S1.insert(6, " ,Tuesday")); // Insert method 
	
	StringBuffer S2=new StringBuffer("Manual Testing");
	System.out.println(S2.replace(0, 6, "API Automation"));// replace method of StringBuffer
	
	StringBuffer s3=new StringBuffer("Tech Pvt Ltd");
	System.out.println(s3.delete(5, 8)); // delete method
	
	StringBuffer s4=new StringBuffer("Ayodhya");
	System.out.println(s4.reverse());// reverse method
	
	StringBuffer s5=new StringBuffer();
	System.out.println(s5.capacity());// capacity method
	
	StringBuffer s6=new StringBuffer("Chandori");
	System.out.println(s6.substring(1));// substring after that index outout will not print
	System.out.println(s6.substring(3, 6));
	
	}

}
