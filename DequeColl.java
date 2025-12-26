package revision;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class DequeColl {

	public static void main(String[] args) {
		// 
		
		Queue q1=new PriorityQueue();
		q1.add(123);
		q1.add(564);
		q1.add(326);
		q1.add(367);
		q1.add(645);
		
		System.out.println(q1);
		
		boolean answer=	q1.contains("Ranu");
		System.out.println(answer);
		
		Queue q2=new PriorityQueue();
         q2.add(653);
		 q2.add(546);
		 q2.addAll(q1);
		System.out.println(q2);
		boolean answer2=q2.contains(367);
	    System.out.println(answer2);
	    
	   boolean answer3= q2.containsAll(q1);
       System.out.println(answer3);
       
     boolean answer4=q2.isEmpty();
     System.out.println(answer4);
     
     Iterator i1=q2.iterator();
     while(i1.hasNext())
     {
    	 System.out.println(i1.next());
     }
     
	
	}
		
	

}
