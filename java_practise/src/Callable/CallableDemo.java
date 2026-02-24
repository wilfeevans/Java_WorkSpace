package Callable;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException 
	{
		mycallable[] job= {
			
				new mycallable(10),
				new mycallable(20),
				new mycallable(30),
				new mycallable(40),
				new mycallable(50),
				new mycallable(60),
				
				
		};
		
		ExecutorService  service= Executors.newFixedThreadPool(3);
		
		for(mycallable jobs: job)
		{
			Future f= service.submit(jobs);
			System.out.println(f.get());
		}
		
		service.shutdown();
		

	}

}
