package Overriding;

import java.util.Scanner;

public class overridingconcept {	

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the bank name");
		String bank= sc.next();
		System.out.println("Enter the loan type");
		String loantype=sc.next();
		 System.out.println(getLoanType(bank,loantype));
		 
	
		}

	public static double getLoanType(String bank,String loantype)
	{
		if(loantype.equalsIgnoreCase("homeloan"))
		{
			return overridingconcept.getBank(bank).homeloan();
		}
		
		else if(loantype.equalsIgnoreCase("carloan"))
		{
			return overridingconcept.getBank(bank).homeloan();
		}
		
		else if(loantype.equalsIgnoreCase("educationloan"))
		{
			return overridingconcept.getBank(bank).homeloan();
		}
		else
		{
			return overridingconcept.getBank(bank).homeloan();
			
		}
		
	}
	public static rbi getBank(String bank)
	{
		if(bank.equalsIgnoreCase("sbi"))
		{
			return new sbi();
		}
		if(bank.equalsIgnoreCase("hdfc"))
		{
			return new hdfc();
		}
		if(bank.equalsIgnoreCase("pnb"))
		{
			return new pnb();
		}
		else
		{
			return new rbi();
		}
		
		
		
		
	}
	
	
}
