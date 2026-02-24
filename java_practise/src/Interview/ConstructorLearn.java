package Interview;

public class ConstructorLearn {
	
	int id;
	 
	ConstructorLearn(int id)
	{
		this.id= id;
	}
	
	public void display()
	{
		System.out.println("test");
	}

	public static void main(String[] args) {
		
		
		ConstructorLearn obj1= new ConstructorLearn(10);
		obj1.display();

	}

}

class sample extends ConstructorLearn
{
	int x;
	sample(int x)
	{
		super(10);
		this.x =x;
	}
	
	
}