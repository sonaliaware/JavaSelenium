package revision;

import java.util.ArrayList;

public class Colllection1 {

	public static void main(String[] args) {
		// WAP on ArrayList 
		// ARrayList is class like a Scanner class thats why we are creating a object

		ArrayList<Object> a1=new ArrayList<Object>();
		a1.add("Ram");
		a1.addFirst('A');
		a1.addLast('Z');
		a1.add(2, "SONALI");
		System.out.println(a1);
		
		ArrayList<Object> a2=new ArrayList<Object>();
		a2.add("Riya"); 
		a2.addFirst("Sham");
		a2.addLast("Sita");
		System.out.println(a2);
		a2.addAll(a1); // in a2 collection a is adding
		System.out.println(a2);
		
	boolean answer=	a1.equals(a2); // equals method
		System.out.println(answer);
		
		a1.clone();//Copy the ArrayList 
		System.out.println(a1);
		
		a1.remove(2);// remove Object at index position
		System.out.println(a1);
		
		a2.removeAll(a1); // remove collection
		System.out.println(a2);
		
		a2.removeLast();// Remove last object
		System.out.println(a2);
		
	boolean b2=	a2.isEmpty();
		System.out.println(b2);
		
		a2.clear();
		System.out.println(a2);
	}

}
