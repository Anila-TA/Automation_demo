package basic_java;

class Animals{
	public void animalMethod() {
		System.out.println("Animal method");
	}
}
class Tiger extends Animals{
	public void tigerMethod() {
		System.out.println("Tiger Method");
	}
}
class Lion extends Animals{
	public void lionMethod() {
		System.out.println("Lion Method");
	}
}
class Elephant extends Animals{
	public void elephantMethod() {
		System.out.println("Elephant Method");
	}
}
public class HierarchicalInheritance {

	public static void main(String[] args) {
		Tiger tg = new Tiger();
		tg.tigerMethod();
		tg.animalMethod();
		
		Lion ln = new Lion();
		ln.animalMethod();
		ln.lionMethod();
		
		Elephant el = new Elephant();
		el.animalMethod();
		el.elephantMethod();
		}
	}


