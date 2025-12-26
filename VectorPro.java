package revision;

import java.util.Enumeration;
import java.util.Vector;

public class VectorPro {

	public static void main(String[] args) 
	{
		// Legacy class vector -java version 1.0
		//methods of vector class
		
		Vector v1=new Vector();
		v1.add(234);
		v1.addFirst(457);// add first element
		v1.addLast("Krish");// add last element
		v1.add(2, true);
		v1.addElement('S');// adding elemnt
		//v1.remove(true);
		
		
		System.out.println(v1);
		System.out.println(v1.capacity());// printing capacity of Vector v1
	    System.out.println(v1.clone());	// clone print same as it is
		
     boolean b1=	v1.contains(false);
    System.out.println(b1);
    System.out.println(v1.remove(3));  
    
    Enumeration e1=  v1.elements();
    
  while (e1.hasMoreElements())
  {
	  System.out.println(e1.nextElement());
  }



	}

}
