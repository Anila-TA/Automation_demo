//Write a program that prompts the user to input an integer and then outputs the number with the digits reveresed.For example if the input is 12345,output is 54321.
package task1;

import java.util.Scanner;

public class Q5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number to reverse:");
		int num =sc.nextInt();
		int rem = 0, rev = 0;

		while (num > 0) {
			rem = num % 10;
			num = num / 10;
			rev = rev * 10 + rem;
		}
		System.out.println("Reversed number: "+rev);

	}

}
