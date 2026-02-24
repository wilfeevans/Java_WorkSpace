package ThisKeyword;

public class SampleThis {
	
	public static void main(String[] args) {
		
		SampleThis obj= new SampleThis();
		obj.p1();
		
		
	}
	




public void p1()
{
	this.p2();
	System.out.println("I am P1 method");
	
}

public void p2()
{
	this.p3();
	System.out.println("I am P2 method");
}

public static void p3()
{
	
	System.out.println("Hi i am P3 method");
}

}