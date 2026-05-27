//Write a program that prompts the user to input a positive integer. It should then output a message indicating whether the number is a prime number
package task1;

import java.util.Scanner;

public class Q11 {

	public static void main(String[] args) {
		int flag = 0;

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int number = sc.nextInt();

		if (number <= 1) {
			flag = 1;
		} else {
			for (int i = 2; i <= number / 2; i++) {
				if (number % i == 0) {
					flag = 1;
					break;
				}
			}
		}

		if (flag == 0)
			System.out.println(number + " is a Prime Number");
		else
			System.out.println(number + " is not a Prime Number");

		sc.close();
	}
}