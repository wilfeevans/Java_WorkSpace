package Interview;

public class RegularExpression {

	public static void main(String[] args) 
	{
		
		String  input = "USER _ @ value &*((^ % $243.83c93 7373abc";
		
	 
		System.out.println(input.matches("\\d"));   
		
		
		
		//To print only digits
		String digits = input.replaceAll("\\D","");
		System.out.println(digits);
		
		//To print non-digits
		String Nondigits = input.replaceAll("\\d","");
		System.out.println(Nondigits);
		
		//To print Word Character
		String wordchar = input.replaceAll("\\W","");
		System.out.println(wordchar);
		
		//To print only special characters _will not come
		String specialchar = input.replaceAll("\\w","");
		System.out.println(specialchar);
		
		//Removes Space
		String space = input.replaceAll("\\s","");
		System.out.println(space);
		
		//Want only Characters
		String OnlyChar= input.replaceAll("[^A-Za-z]","");
		System.out.println(OnlyChar);
		
		//Only SpecialCharacters and digits
		String OnlySpecCharDigit= input.replaceAll("[A-Za-z]","");
		System.out.println(OnlySpecCharDigit);
		
		//Only SpecialCharacters
		String OnlySpecChar= input.replaceAll("[A-Za-z0-9]","");
		System.out.println(OnlySpecChar);
				
		//Want only Special Characters
		String OnlyspChars= input.replaceAll("[$A-Za-z0-9]","");
		System.out.println(OnlyspChars);
		
		//Split only special characters
		String[] SplitSpecial = input.split("[^A-Za-z0-9]");
		for(String sp:SplitSpecial)
		{
			System.out.println(sp);
		}
		
		System.out.println("123".matches("\\d"));
		
		
		
				
				
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
