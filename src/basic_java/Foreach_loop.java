package basic_java;

import java.util.Scanner;

public class Foreach_loop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		System.out.println("Enter the names: ");
		String[] names = new String[size];
//		sc.nextLine();
		for (int i = 0; i < size; i++) {
			names[i] = sc.next();
		}
		for (String temp : names) {
			System.out.println(temp);
		}
	}
}
