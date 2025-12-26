package revision;

public class matchesString {

	public static void main(String[] args) {
		// matches function
		
		String a="Testing";
	//String is Start with T	
	boolean answer=	a.matches("T(.*)");
	System.out.println(answer);
	
	//String end with g
	boolean answer1=a.matches("(.*)g");
	System.out.println(answer1);
	
	//String Contain ing 
	boolean answer2=   a.matches("(.*)ing(.*)");
	System.out.println(answer2);
	
	
	}

}
