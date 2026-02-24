package StringBuffer;

public class StringLearn {

	public static void main(String[] args) 
	{
	
		String str="Wilfred";
		String str1= str.concat("Vanspall");
		
		System.out.println(str.hashCode());
		System.out.println(str1.hashCode());
		
		
		System.out.println(str);
		System.out.println(str1);
		
		
		StringBuffer st=new StringBuffer("Sample");
		StringBuffer st1= st.append("Vanspall");
		
		System.out.println(st);
		System.out.println(st.hashCode());
		System.out.println(st1.hashCode());
		
		
		
		
		
		

	}

}
