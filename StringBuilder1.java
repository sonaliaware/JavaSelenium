package revision;

public class StringBuilder1 {

	public static void main(String[] args) {
		// StringBuilder Methods
		
		StringBuilder s1=new StringBuilder("Automation&ManUL");
		System.out.println(s1.append("Testing"));// Append StringBuilder method
		
		StringBuilder s2=new StringBuilder("Sonali Aware");
		System.out.println(s2.insert(7, "Krishan "));
	System.out.println(	s2.reverse());
		StringBuilder S3=new StringBuilder("API Testing");
		System.out.println(S3.replace(4, 5,"Auto "));
		
		StringBuilder s4= new StringBuilder("Rampal");
	System.out.println(s4.delete(0, 3));
	
	StringBuilder s5= new StringBuilder("RAMAYAN");
System.out.println(s5.substring(4));
System.out.println(s5.substring(3, 4));
	}

}
