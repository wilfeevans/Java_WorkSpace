package Learnings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class AlphabiticalOrder {

	public static void main(String[] args) 
	{
		System.out.println("=====Reverse Function=====");
	     StringBuffer sb= new StringBuffer("Wilfred Vanspall");
	     System.out.println(sb.reverse());
	     
	     System.out.println("====Split String Action 1====");
	     String str= new String("Wilfred Vanspall");
	     for(int i=0; i<str.length();i++)
	    	 {
	    	    System.out.println(str.charAt(i));
	    	 }
		 
	     
		//Split function
	     System.out.println("====Split Function Action 2====");
	     
	     String str1 = "Wilfred Vanspall";
	     String[] st =str1.split("");
	     
	     for(int i=0; i<st.length; i++)
	     {
	    	 System.out.println(st[i]);
	     }
	     
	     
	     System.out.println("=========Alphabitical Order=======");
	     ArrayList al= new ArrayList();
	     String str2 = new String("wilfred vanspall");
	     System.out.println(str2.length());
	     
	     String[] str3 = str2.split("");
		 for(int i=0;i<str3.length; i++)
		 {
			al.add(str3[i]);
			
		}
		 Collections.sort(al);
		 System.out.println(al);
	}

}
