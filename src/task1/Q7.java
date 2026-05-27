//Write a program to print Fibonacci series of n terms where n is input by user: 0 1 1 2 3 5 8 13 24...
package task1;

import java.util.Scanner;

public class Q7 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number: ");
		int num=sc.nextInt();
		int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b);

        for (int i = 2; i < num; i++) {
            int next = a + b;
            System.out.print(" " + next);

            a = b;
            b = next;
        }
	}
}
