package revision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Collectionsmethod {

	public static void main(String[] args) 
	{
		// Collections Methods
		
		Collection number=new ArrayList();
		number.add(200);
		number.add(900);
		number.add(120);
		number.add(456);
		number.add(413);
		number.add(120);
		System.out.println(number);
		
	//	Collections.sort(a1);// collections.sort()
	//	System.out.println(a1);
		
		System.out.println(	Collections.min(number));// print Min value
		
		Collections.max(number);
		System.out.println(Collections.max(number));//print Max value
		
Collections.frequency(number, 120);
System.out.println(Collections.frequency(number, 120));

List l1=new ArrayList();
l1.add(124);
l1.add(135);
l1.add(956);
l1.add(465);
l1.add(325);
System.out.println(l1);// ArrayList

Collections.sort(l1);// sort 
System.out.println("Sort order="+l1);

Collections.reverse(l1);// collection return in reverse order
System.out.println("Reverse order ="+l1);

Collections.shuffle(l1);// Shuffle order
System.out.println("Shuffle order="+l1);

int index=Collections.binarySearch(l1, 465);
System.out.println(index);


Collections.rotate(l1, 1);
 System.out.println(l1);

 List l2=new ArrayList();
 l2.add(124);
 l2.add(146);
 l2.add(158);
 l2.add(163);
 l2.add(166);
System.out.println(l2);

System.out.println(Collections.disjoint(l1, l2));
// disjoint method will identify same value in both array or not
// no common element

Collections.fill(l2, 11);// fill will replace the l2 element in 0
System.out.println(l2);

Collections.copy(l2, l1);// copy L1 in L2
System.out.println(l1);

Collections.replaceAll(l1, 465, 900);// replace all 
System.out.println(l1);

// Singleton ()

//Collections.synchronizedList();

	}

}
