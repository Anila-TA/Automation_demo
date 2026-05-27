package basic_java;
//same method name and different signatures
public class MethodOverloadingPoly {
	
	public void add() {
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a ,int b) {
		int c= a+b;
		System.out.println(c);
	}
	public void add(double a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	
	public void add(int a,int b,int c) {
		int sum = a+b+c;
		System.out.println(sum);
	}

	public static void main(String[] args) {
		MethodOverloadingPoly ob = new MethodOverloadingPoly();
		ob.add();
		ob.add(20, 30);
		ob.add(30.5, 20.6);
		ob.add(20, 30, 50);

	}

}
