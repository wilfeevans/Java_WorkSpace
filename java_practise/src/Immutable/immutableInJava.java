package Immutable;

public class immutableInJava 
{
	
	private int i;
	
	immutableInJava(int i)
	{
		this.i=i;
	}

	public immutableInJava modify(int i) 
	{
		if(this.i==i)
		{
			return this;
		}
		else
		{
			return new immutableInJava(i);
		}
	}
	
	public static void main(String[] args) 
	{
		immutableInJava j1= new immutableInJava(10);
		immutableInJava j2= j1.modify(100);
		immutableInJava j3= j1.modify(10);
		System.out.println(j1==j3);
		System.out.println(j2==j3);
		
		
		
		
		

	}

}
