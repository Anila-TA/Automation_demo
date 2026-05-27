//Write a program to enter the numbers till the user wants and at the end it should display the count of positive,negative and zeroes entered.
package task1;

import java.util.Scanner;

public class Q12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number size:");
		int size = sc.nextInt();
		System.out.println("Enter the numbers:");
		int[] num = new int[size];
		int zero_count = 0, pos_count = 0, neg_count = 0;
		for (int i = 0; i < size; i++) {
			num[i] = sc.nextInt();
			if (num[i] == 0) {
				zero_count++;
			} else if (num[i] > 0) {
				pos_count++;
			} else if (num[i] < 0) {
				neg_count++;
			}
		}
		System.out.println("Zero count: " + zero_count);
		System.out.println("Positive count: " + pos_count);
		System.out.println("Negative count: " + neg_count);
	}
}
