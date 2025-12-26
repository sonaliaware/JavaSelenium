package revision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Collectionsprogr {

	public static void main(String[] args) 
	{
		// Synchronized
		
		List l1=new ArrayList()	;	
		l1.add("Ram");
		l1.add("Seema");
		l1.add("Sona");
		System.out.println(l1);
		
List Synch=		Collections.synchronizedList(l1);
System.out.println(Synch);

	}

}
