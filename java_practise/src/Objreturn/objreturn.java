package Objreturn;

public class objreturn {

	public static void main(String[] args)
	{
		objreturn ob=object();
		ob.add();

	}

	public static objreturn object()
	{
		objreturn obj= new objreturn();
		return obj;
		
		
	}
	
	
	public void add()
	{
		int sum= 20 +  30;
		System.out.println(" The sum:" + sum);
		
	}
	
}
