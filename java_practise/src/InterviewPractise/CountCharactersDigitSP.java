package InterviewPractise;

public class CountCharactersDigitSP {

	static String stp;
	public static void main(String[] args)
	{
	    int count=0; 
		 String str="dgfgfjfjjfj2343553%^^&&**^%$";
		 
		 String[] st = str.split("[^A-Za-z]");
		 for(String stc: st)
		 {
			 stp = stc;
		 }
		 System.out.println(stp);
		  for(char c: stp.toCharArray())
		  {
			   count++;
			  
		  }
		 
		System.out.println("Alphabets :" + count);
		 
		 count =0;
		
		String[] num = str.split("[^0-9]");
		 for(String nos: num)
		 {
			 stp = nos;
		 }
		 System.out.println(stp);
		  for(char c: stp.toCharArray())
		  {
			   count++;
			  
		  }
		 
		System.out.println("Number :" + count);
		
		count =0;
		
		// String sp =str.replaceAll("[A-Za-z0-9]", "");
		// System.out.println(sp);
		 

			String[] sts = str.split("[A-Za-z0-9]");
			 for(String stc: sts)
			 {
				 stp = stc;
			 }
			 System.out.println(stp);
			  for(char c: stp.toCharArray())
			  {
				   count++;
				  
			  }
			 
			System.out.println("Alphabets :" + count);
			
		
		

	}

}
