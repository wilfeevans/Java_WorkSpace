package Collectio;

import java.util.ArrayList;
import java.util.Collections;

public class collectionsSortting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList a=new ArrayList();
		a.add("M");
		a.add("A");
		a.add("F");
		a.add("Q");
		a.add("P");
		a.add("S");
		a.add("B");
		a.add(10);
		//a.add(null);
		System.out.println(a);
		Collections.sort(a,new Mycomparator());
		System.out.println(a);

	}

}
