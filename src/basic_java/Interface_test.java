package basic_java;

interface Bike{
	public void acceleration();
	public void speed();
}

interface Vehicle{
	public void mileage();
}

class Splender implements Bike,Vehicle{

	@Override
	public void mileage() {
		System.out.println("Mileage");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Acceleration");
		
	}

	@Override
	public void speed() {
		System.out.println("Speed");
		
	}
	
}

public class Interface_test {

	public static void main(String[] args) {
		Splender sl= new Splender();
		sl.acceleration();
		sl.speed();
		sl.mileage();

	}

}
