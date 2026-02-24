package MethodOverriding;

public class overriding {

	static String  bank="sbi";
	static String loantype="homeloan  ";
	
	
	public static void main(String[] args)
	{    
		overriding obj= new overriding();
		System.out.println(obj.getROI(bank,loantype));
	}
	
	public double getROI(String bank, String loantype)
	{
		if(loantype.equalsIgnoreCase("homeloan"))
		{
			return overriding.getbank(bank).homeloan();
		}
		else if(loantype.equalsIgnoreCase("carloan"))
		{
			return overriding.getbank(bank).carloan();
		}
		else if(loantype.equalsIgnoreCase("educationloan"))
		{
			return overriding.getbank(bank).educationloan();
		}
		
		else
		{
			return overriding.getbank(bank).homeloan();
		}
		
	}
	public static rbi getbank(String bank)
	{
		if(bank.equalsIgnoreCase("sbi")) 
		{
		   return new sbi();	
		}
		
		else if(bank.equalsIgnoreCase("hdfc")) 
		{
		   return new hdfc();	
		}
		
		else if(bank.equalsIgnoreCase("pnb")) 
		{
		   return new pnb();	
		}
		
		else
		{
			
			return new rbi();
		}
	}

}
