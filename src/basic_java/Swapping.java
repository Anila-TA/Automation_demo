package basic_java;

public class Swapping {

	public static void main(String[] args) {
		//With temporary variable
		int num1=10,num2=20,temp;
		temp=num1;
		num1=num2;
		num2=temp;
		System.out.println("Num1= "+num1);
		System.out.println("Num2= "+num2);
		
		//Without temporary variable
		int a=10,b=20;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("A= "+a);
		System.out.println("B= "+b);
	}

}
