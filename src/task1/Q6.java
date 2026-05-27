//Write a program that reads a set of integers, and then prints the sum of the even and odd numbers.
package task1;

import java.util.Scanner;

public class Q6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number size");
		int size = sc.nextInt();
		System.out.println("Enter the numbers:");
		int sum_even = 0, sum_odd = 0;
		for (int i = 0; i < size; i++) {
			int num = sc.nextInt();
			if (num % 2 == 0) {
				sum_even += num;
			} else {
				sum_odd += num;
			}
		}
		System.out.println("Sum of odd numbers: " + sum_odd);
		System.out.println("Sum of even numbers: " + sum_even);
	}

}
