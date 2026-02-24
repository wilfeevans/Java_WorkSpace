package StringBuffer;

public class StringCapacityConstructor 
{

	public static void main(String[] args) 
	{
	
		StringBuffer sb= new StringBuffer();
		sb=sb.append("abcdefghijklmnopqrst");
		System.out.println(sb.capacity());
		
		StringBuffer sb1= new StringBuffer(1000);
		System.out.println(sb1.capacity());
		
		StringBuffer sb2= new StringBuffer("Durga");
		System.out.println(sb2.capacity());
		
		
		

	}

}
