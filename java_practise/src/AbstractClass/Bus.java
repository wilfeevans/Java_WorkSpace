package AbstractClass;

public  class Bus extends Vehicle {

	@Override
	public int noOfWheels() {
		
		return 6;
	}

	@Override
	public int noOfSeat() {
		return 50;
		
	}

	
	public static void main(String[] args) {
		
		Bus bus= new Bus();
		System.out.println(bus.noOfWheels());
		System.out.println(bus.noOfSeat());
		
	}
	
	
}
