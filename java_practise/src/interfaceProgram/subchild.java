package interfaceProgram;

public class subchild extends childinterface
{

public static void main(String[] args)
{
	subchild sc=new subchild();
	sc.stringmethod("Sample");
	callingfun("hello");
}

	@Override
	public void stringmethod(String str) 
	{
	    System.out.println(str);
		
	}

	
	
	
}
