package basic_java;
import basic_java.AccessModifier;

class BasicAnimal{
	public void eat() {
		System.out.println("Eat method");
	}
	public void sleep() {
		System.out.println("Sleep method");
	}
}
class Monkey extends BasicAnimal{
	public void jump() {
		System.out.println("Jump Method");
	}
	public void bite() {
		System.out.println("Bite Method");
	}
}
class Human extends Monkey{
	public void speak() {
		System.out.println("Speak");
	}
}
public class Inheritancetest{

	public static void main(String[] args) {
		Human hn= new Human();
		hn.bite();
		hn.eat();
		hn.jump();
		hn.sleep();
		hn.speak();
		
		Monkey mk = new Monkey();
		mk.bite();
		mk.eat();
		mk.sleep();
		mk.jump();
		
		BasicAnimal ba = new BasicAnimal();
		ba.eat();
		ba.sleep();
	}

}
