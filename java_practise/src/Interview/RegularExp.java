package Interview;

public class RegularExp {

	public static void main(String[] args) 
	{
	
		String input = "USER_&#*#*&#*#@9373   737393_djk  fhdjfAdrjeS";
		String number = "7474884";
		System.out.println(number.matches("\\d+"));	
		
		//To get only digits means D - Stand for non-digit  
		System.out.println(input.replaceAll("\\D",""));
		
		//To get only non word characters 
		System.out.println(input.replaceAll("\\W",""));
		
		//To get only special characters
		System.out.println(input.replaceAll("\\w",""));
		
		//To remove white space
		System.out.println(input.replaceAll("\\s",""));
		 
		//String sp ="_";
		System.out.println(input.replaceAll("[^A-Z]",""));
		
		
		
		

	}

}
