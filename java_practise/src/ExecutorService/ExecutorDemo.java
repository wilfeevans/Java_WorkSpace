package ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorDemo
{

	public static void main(String[] args)
	{
		PrintJob[] job= {
			new PrintJob("John"),
			new PrintJob("Ken"),
			new PrintJob("Lee"),
			new PrintJob("King"),
			new PrintJob("Steve"),
			new PrintJob("Jack"),
				
		};
		
		ExecutorService service= Executors.newFixedThreadPool(3);
		for(PrintJob jobs: job)
		{
			service.submit(jobs);
		}
		
		
		service.shutdown();
		

	}

}
