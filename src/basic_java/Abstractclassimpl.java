package basic_java;
//hiding inner implementation details
abstract class Cars{//this class has one abstract method and regular method
	abstract public void mileage();//abstract methods can just be declared without implementation
	public void speedLimit() {
		System.out.println("SpeedLimit");
	}
}
class BMW extends Cars{

	@Override
	public void mileage() {
		System.out.println("Mileage BMW");	
	}
	
}
class Audi extends Cars{
	public void mileage() {
		System.out.println("Mileage Audi");
	}
}
public class Abstractclassimpl {

	public static void main(String[] args) {
		Audi a=new Audi();
		a.mileage();

	}

}
