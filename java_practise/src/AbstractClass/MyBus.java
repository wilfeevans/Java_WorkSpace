package AbstractClass;

public class MyBus extends NewVehicles {

	public static void main(String[] args) 
	{
	      MyBus mybus= new MyBus();		
          System.out.println("No of wheels for bus:" + mybus.wheels());
	}

	@Override
	public int wheels() 
	{
		 return 4;		
	}

}
