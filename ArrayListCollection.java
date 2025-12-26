package revision;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListCollection {

	public static void main(String[] args) {
		// 
		
		ArrayList A1=new ArrayList();
		A1.add("Aditi");
		A1.addFirst("Rajesh");
		A1.add('F');
		A1.add("Ira");
		A1.add(3, 231);
		System.out.println(A1); // ArrayList having Heterogeneous & homogeneous data
		
	boolean B1=	A1.contains("Shivam");// is object available in arrayList 
	System.out.println(B1);
	
	A1.clone();  // Copy ArrayList
	System.out.println(A1);
	
	boolean b2=A1.equals(B1); // verify equal
	System.out.println(b2);
	
	//A1.clear();
	//System.out.println(A1);
	
	
	Iterator i1=A1.iterator();
	//iterator is a non static method of ArrayList
	//Iterator is return type of iterator & its a interface 
boolean answer1=	i1.hasNext();
System.out.println(answer1);

i1.next();
System.out.println(i1.next());
		


	}

}
