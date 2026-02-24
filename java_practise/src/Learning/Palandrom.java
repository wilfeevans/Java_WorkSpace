package Learning;

import java.util.Collections;

public class Palandrom {

	public static void main(String[] args)
	{
	
		String word=new String("Wilfred");
		String str= new StringBuffer(word).reverse().toString();
		System.out.println(str);
		
		StringBuffer s= new StringBuffer("sam");
		System.out.println(s.reverse());
		

	}

}
