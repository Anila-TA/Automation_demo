package basic_java;

//method overriding-same method name, same signature and different implementation
class Parent1 {
	public void job() {
		System.out.println("Doctor");
	}
}
class Son extends Parent1 {

	@Override
	public void job() {
		super.job();
	}
//	public void job() {
//		System.out.println("Engineer");
//		super.job();// refer object of immediate parent
//	}

}

public class MethodOverridingPoly {

	public static void main(String[] args) {
		Son ob = new Son();
		ob.job();
	}
}
