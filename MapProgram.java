package revision;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MapProgram {

	public static void main(String[] args)
	{
		// MAp is used to stored <Key & Value> paired data
		//Put Method
		// Map does not Follow indexing & order of insertion
		//Use -to stored username & password
		// having unique key & may Be duplicate value
		
		Map m1=new HashMap();
		m1.put(12, "Radha");
		m1.put(23, "Rakhi");
		m1.put(19, true);
		m1.put(28,'T');
		System.out.println(m1);
		
		Map m2=new HashMap();
		m2.put(300, "NESC");
		m2.putAll(m1);// adding all collection
		System.out.println(m2);
		
		boolean answer=m2.equals(m1); //Equals method
		System.out.println(answer);
		
		boolean answer2=m2.containsKey(19);// Contains key
		System.out.println(answer2);
		
		boolean answer3=m2.isEmpty(); // is empty
		System.out.println(answer3);
		
		boolean answer4=m2.containsValue(true);// Contains value
		System.out.println(answer4);
		
		m2.replace(19, true, "Ira");//Replace key, old value, new value
		System.out.println(m2);
		
m2.remove(23);
System.out.println(m2);// remove Key
m2.remove(28, 'T');
System.out.println(m2);// Remove key & Value

int i1=m2.size();
System.out.println(i1);

//Collection <Object>=m2.values();
//Set<Integer>= m2.keyset();
//enterySet();	

//  for(String s1:m1.values ())
//{
//	System.out.println(s1);
//}


}

}
