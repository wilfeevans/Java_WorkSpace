package Callable;

import java.util.concurrent.Callable;

public class mycallable implements Callable
{
	int num;
	mycallable(int num)
	{
		this.num=num;
	}
	

	@Override
	public Object call() throws Exception
	{
		System.out.println(num +" : "+ Thread.currentThread().getName() );
		
		int sum=0;
		for(int i=1; i<=num; i++)
		{
			sum= sum+i;
		}
		return sum;
		
	}
	
	
	
	

}
