package basic_java;

class Parent {
	int age;
	String name;

	public void parentMethod() {
		System.out.println("Job");
	}
}

class Child extends Parent {
	String quali;

	public void childMethod() {
		System.out.println("Degree");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		Child ob = new Child();
		ob.childMethod();
		ob.parentMethod();
	}
}
