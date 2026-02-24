package StringBuffer;

public class stringBuf {

	public static void main(String[] args) 
	{
	
		StringBuffer sb= new StringBuffer(5);
		String s="";
		System.out.println(sb.capacity());
		
		if(sb.equals(s))
		{
			System.out.println("Match 1");
		}
		else if((sb.toString()).equals(s))
		{
			System.out.println("Match 2");
		}
		else
		{
			System.out.println("No Match");
		}

	}

}
