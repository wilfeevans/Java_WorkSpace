package Interview;

public class Testnumber {

	public static void main(String[] args)
	{
	
		 System.out.printf("%.1f",0.1+0.2);
		 System.out.println(0.1+0.4);
		 
		 System.out.println(0.0/0.0);
		 try
		 {
		 System.out.println(9/0); //arithmetic exception
		 }
		 catch(Exception e)
		 {
			 System.out.println("Exception Handled" +e);
		 }
		 
		 System.out.println(9/0.0);

	}

}
