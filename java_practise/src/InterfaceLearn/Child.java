package InterfaceLearn;

public class Child implements Parent1,Parent2 {

	@Override
	public void method1() 
	{
	          System.out.println("Hi I am Parent Method1");
		
	}

	@Override
	public void method2() {
		
		 System.out.println("Hi I am Parent Method2");
		
	}

}
