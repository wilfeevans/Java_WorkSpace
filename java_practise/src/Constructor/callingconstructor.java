package Constructor;

public class callingconstructor {

	
		
		callingconstructor()
		{
			this(10);
			System.out.println("No argument constructor");
		}
		
		callingconstructor(int i)
		{
			
			this("Wilfred");
			System.out.println("Int argument constructor");
			
		}
		
		callingconstructor(String str)
		{
			System.out.println("String argument constructor");
			
		}
		
		public static void main(String[] args)
		{
			callingconstructor obj=new callingconstructor();
			
		}

}
