package basic_java;

import java.util.Scanner;

public class String_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size = sc.nextInt();
		System.out.println("Enter String values:");
		String[] fruits = new String[size];
		for (int i = 0; i < size; i++) {

			fruits[i] = sc.nextLine();
		}
		System.out.println("Array elements:");
		for (int i = 0; i < size; i++) {
			System.out.println(fruits[i]);
		}

	}

}
