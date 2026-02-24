package InterviewLearn;

public class StringReverse {

	public static void main(String[] args)
	{
	
		String str = new String("Wilfred Vanspall");
		StringBuffer sb= new StringBuffer(str);
		System.out.println(sb.reverse());
		
		for(int i=0;i<str.length(); i++)
		{
			System.out.println(str.charAt(i));
		}
		
		

	}

}
