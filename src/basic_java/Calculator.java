package basic_java;

public class Calculator {

	public static void main(String[] args) {
		char s = '/';
		int a = 10, b = 5, result;

		switch (s) {
		case '+':
			result = a + b;
			System.out.println("Result is " + result);
			break;
		case '-':
			result = a - b;
			System.out.println("Result is " + result);
			break;
		case '*':
			result = a * b;
			System.out.println("Result is " + result);
			break;
		case '/':
			result = a / b;
			System.out.println("Result is " + result);
			break;
		}
	}

}
