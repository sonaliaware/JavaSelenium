package revision;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionPro {

	public static void main(String[] args)
	{
		// to find collection interface properties
		
		Collection c1=new ArrayList();
	c1.add(200);
	c1.add(220);
	c1.add(245);
	c1.add(475);
	c1.add(563);
	c1.add(140);
	System.out.println(c1);
	
	Collection c2=new ArrayList();
	c2.add("NESC");
	
	c2.addAll(c1);
	System.out.println(c2);
	
	c2.removeAll(c1);
	System.out.println(c2);
	
boolean answer=c2.isEmpty();
System.out.println(answer);
	
		
	}

}
