//Write a program to take 10 integers from keyboard using loop and print their average value on the screen.
package task1;

import java.util.Scanner;

public class Q8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 10 numbers");
		int num = 0;
		for (int i = 0; i < 10; i++) {
			num = sc.nextInt();
		}
		System.out.println("Average of numbers.");
		int sum = 0;
		for (int i = 0; i < 10; i++) {
			sum = sum + num;
		}
		int avg = 0;
		avg = sum / 10;
		System.out.print(avg);

	}

}
