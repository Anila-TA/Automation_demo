package basic_java;

class Animal{
	public void animalMethod() {
		System.out.println("Animal method");
	}
}
class Dog extends Animal{
	public void dogMethod() {
		System.out.println("Dog barks");
	}
}
class Puppy extends Dog{
	public void pupMethod() {
		System.out.println("Puppy method");
	}
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		Puppy ob = new Puppy();
		ob.animalMethod();
		ob.dogMethod();
		ob.pupMethod();
	}

}
