package HashTable;

import java.util.Hashtable;

public class HashTableDemo {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		Hashtable h= new Hashtable();
		h.put(new Temp(11),"Durga");
		h.put(new Temp(20),"Sam");
		h.put(new Temp(13),"Lion");
		h.put(new Temp(9),"Tiger");
		h.put(new Temp(23),"Horse");
		h.put(new Temp(79),"Dog");
     	h.put(new Temp(42),"Cat");
		h.put(new Temp(37),"Cow");
//		h.put(new Temp(62),"Sparrow");
//		//h.put(new Temp(71),"Elephant");		
		System.out.println(h);
		
		
		
	}

}
