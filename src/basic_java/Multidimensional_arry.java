package basic_java;

import java.util.Scanner;

public class Multidimensional_arry {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] ar = new int[2][3];//2x3 matrix[r][c]
		System.out.println("Enter values:");
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {
				ar[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(ar[i][j] + " ");
			}
			System.out.println();
		}
	}
}
