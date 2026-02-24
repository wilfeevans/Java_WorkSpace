package OTPgeneration;

public class otp {

	public static void main(String[] args) 
	{
	
		Integer a= (int)(Math.random()* 10000);
		
		 String str= a.toString();
		 
		 int[][] array= new int[2][3];
		 
		 
			
		 
		if(str.length()<4)
		{
		System.out.println("OTP:" + "0" +  a);
		}
		
		else if(str.length()<3)
		{
			System.out.println("OTP:" + "00" +  a);
		}
		else
		{
			System.out.println("OTP:" +  a);
			
		}
		

	}

}
