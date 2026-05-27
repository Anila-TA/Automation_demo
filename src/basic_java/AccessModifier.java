package basic_java;

public class AccessModifier {
	private int a = 10;// within class
	protected int b = 11;// within class,package,different package extends to subclass
	int s = 11;// default access modifier
	public int ab = 90;

	public static void main(String[] args) {
		AccessModifier ac = new AccessModifier();
		System.out.println(ac.a);
	}

}
