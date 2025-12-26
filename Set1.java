package revision;

import java.util.HashSet;
import java.util.Set;

public class Set1 {

	public static void main(String[] args) {
		// find Set properties
		
		Set s1=new HashSet();
		s1.add("Reena");
		s1.add('D');
		s1.add(235);
		s1.add("Going to school");
		s1.add(false);
		
		System.out.println(s1); // Set print the value as per Hashcode
		// Set not follow Indexing & order of indexing
		s1.iterator();
		
		boolean answer=s1.contains(false);
		System.out.println(answer);
	}

}
