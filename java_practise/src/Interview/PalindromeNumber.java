package Interview;

import java.util.Scanner;

public class PalindromeNumber {

       
	public static void main(String[] args)
	{
	
		System.out.println("Enter the number");
		Scanner sc= new Scanner(System.in);
		String str = sc.next();
		String reverse ="";
		
        String[] st = str.split("");
        for(int i=st.length-1;i>=0;i--)
        {
          reverse = reverse + st[i];
          
        }
        
        if(str.equals(reverse))
        {
        	System.out.println("Palindrome");
        }
        else
        {
        	System.out.println("Not a Palindrome");
        }
    
        System.arraycopy(reverse, 0, st, 0, 0);
         
	}

}
