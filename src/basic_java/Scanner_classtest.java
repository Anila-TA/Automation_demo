package basic_java;

import java.util.Scanner;

public class Scanner_classtest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter two numbers: ");
//		int a= sc.nextInt();
//		int b= sc.nextInt();
//		int sum= a+b;
//		System.out.println("Sum is: "+sum);
		
//		System.out.print("Enter name: ");
//		String a=sc.next();
//		String b=sc.next();
//		System.out.println(a+" "+b);
		
//		System.out.print("Course name:");
//		String c=sc.nextLine();
//		System.out.println(c);
		
		System.out.print("Enter a string:");
		char a= sc.next().charAt(3);
		System.out.println(a);
		
	}
}