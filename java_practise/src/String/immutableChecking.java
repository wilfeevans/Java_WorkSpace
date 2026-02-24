package String;

public class immutableChecking {

	public static void main(String[] args)
	{
		String s1= new String("Durga");
		
		String s2=s1.concat("Software");
		System.out.println(s1);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		StringBuffer sb1= new StringBuffer("Stanes");
		StringBuffer sb2=sb1.append("School");
		System.out.println(sb1);
		
		System.out.println(sb1.hashCode());
		System.out.println(sb2.hashCode());
		
		
	}

}
