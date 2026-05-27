package basic_java;

public class MethodPg {

	public static void main(String[] args) {
		MethodPg ob = new MethodPg();
		ob.add();
		ob.sub(30, 10);
		System.out.println(ob.mul());
		System.out.println(ob.div(20.0, 10.0));
	}
	
	//method without return type and  without parameters
	public void add() {
		int a=10,b=20;
		int c= a+b;
		System.out.println(c);
	}
	
	//method without return type and with parameters
	public void sub(int a,int b) {
		int c= a+b;
		System.out.println(c);
	}
	
	//method with return type and without parameters
	public int mul() {
		int a=20,b=10;
		int c=a*b;
		return c;	
	}
	
	//method with return type and with parameters
	public double div(double a,double b) {
		double c= a/b;
		return c;
	}
}
