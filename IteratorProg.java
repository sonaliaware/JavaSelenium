package revision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorProg {

	public static void main(String[] args)
	{
       ArrayList a1=new ArrayList();
       a1.add(20);
       a1.add(22);
       a1.add(33);
       System.out.println(a1);
       
    Iterator i1=   a1.iterator();
    
    while(i1.hasNext());
    {
    	System.out.println(i1.next());
    }

   

	}

}
