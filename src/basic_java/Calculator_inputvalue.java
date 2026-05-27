package basic_java;

import java.util.Scanner;

public class Calculator_inputvalue {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter first number:");
		int a =sc.nextInt();
		System.out.println("Enter second number:");
		int b=sc.nextInt();
		System.out.println("Enter an operator(+,-,*,/):");
		char op=sc.next().charAt(0);
		int result=0;
		switch(op) {
		case '+':
			result=a+b;
			System.out.println(result);
			break;
		case '-':
			result =a-b;
			System.out.println(result);
			break;
		case '/':
			result=a/b;
			System.out.println(result);
			break;
		case '*':
			result =a*b;
			System.out.println(result);
			break;
		}
		

	}

}
