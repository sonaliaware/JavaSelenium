package revision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;


public class ArrayListCollection2 {

	public static void main(String[] args) 
	{
	 ArrayList <Object>a1=new ArrayList<Object>();
	 a1.add('F');
	 a1.add("Jijika");
	 a1.add(1, "kavya");
	 a1.add(1234);
	 System.out.println(a1);
	 
	Boolean answer= a1.isEmpty();
	System.out.println(answer);
	
	Iterator i1=a1.iterator();
	//a1.add(265);
	//System.out.println(a1);
	//Using Iterator will get the iterator only in Forward Direction
	//Iterator is a Interface variable =Arraylist referance variable
	//(interface is non static method of arrayList)
System.out.println("Forward iterator using Iterator");	
  
while(i1.hasNext())// iterator -abstract Method - true or false 
{
	System.out.println(i1.next());// Abstract method which Print next object 
}
       ListIterator i2=a1.listIterator();
       System.out.println("ListOfIterator print backword & Forward iterations");
      while( i2.hasNext())// Forward iterator
      {
    	  System.out.println(i2.next());
      }
      System.out.println("ListOfIterator in backword direction");
      while(i2.hasPrevious())//for backword Iterator
{
	System.out.println(i2.previous());
}
	

	}

}