package Interview;

public class StringReverse {

	public static void main(String[] args) 
	{
	
		 StringBuffer sb= new StringBuffer("Wilfred Vanspall");
		 System.out.print(sb.reverse() +" ");
		 
		 String str = "Wilfred Vanspall";
		 System.out.println();
		 String[] strss = str.split("[^A-Za-z]+");
		 	   System.out.println(strss[0]);
		 	  System.out.println(strss[1]);
		 	  
		  String stp = "Wilfred Vanspall";
		  String[] s = str.split("");
		 	  
		  for(int i=s.length-1 ; i>=0 ;i--)
		  {
		 	 System.out.print(s[i].replaceAll("\\s","")); 
		  }
		 
		 
		  
		 
		 

	}

}
