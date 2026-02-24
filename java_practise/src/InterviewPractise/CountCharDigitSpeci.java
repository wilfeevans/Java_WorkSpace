package InterviewPractise;

public class CountCharDigitSpeci {

	public static void main(String[] args) 
	{
	
		String str ="hkdkfdfhdjkfhuuirir#$3553636*&***(*dgdd";
		
		int letter =0;
		int number =0;
		int special =0;
		
		for(char c: str.toCharArray())
		{
			if(Character.isAlphabetic(c))
			{
				 letter++;
			}
			else if(Character.isDigit(c))
			{
				number++;
			}
			else
			{
				special++;
			}
		}
		
		
		System.out.println("Total Letters : " +letter );
		System.out.println("Total Number : " +number );
		System.out.println("Total Digit : " +special );
		
		

	}

}
