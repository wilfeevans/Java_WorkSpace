package StringBuffer;

public class NewStringBuffer {

	public static void main(String[] args) 
	{
		
		String st = new String("Sample");
		String str = new String("Sample");
		System.out.println(st == str);
		System.out.println(st.equals(str));
		
		System.out.println("=============================");
		
		StringBuffer sb1= new StringBuffer(st);
		StringBuffer sb2= new StringBuffer(str);
		System.out.println(sb1 == sb2);
		System.out.println(sb1.equals(sb2));
	
		System.out.println("=============================");
		String stb1 = sb1.toString();
		String stb2 = sb2.toString();
		System.out.println(stb2.equals(stb1));
		System.out.println(stb1 == stb2);
		
		
		
		
		
		

	}

}
