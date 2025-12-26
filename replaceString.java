package revision;

public class replaceString {

	public static void main(String[] args) {
		 //Replace String method
		
		String a= "java Selenium Automation Testing";
		
		System.out.println(a.replace('j', 'J'));// replace char
		
		System.out.println(a.replace("java", "Python")); //Replace String 
		
	
	String b="Automation Testing";
		//remove all small letters
	System.out.println(b.replaceAll("[a-z]", "" ));
	    // remove all capital letters
	System.out.println(b.replaceAll("[A-Z]", ""));
     // remove all Numbers
	String c="New English school 2 1 1 3 4";
	System.out.println(c.replaceAll("[0-9]", ""));
	
	}

}
