package basic_java;

import java.util.Scanner;

public class Array_java {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter array size:");
		int arsize = sc.nextInt();
		int[] ar = new int[arsize];
		System.out.print("Enter array elements:");
		for (int i = 0; i < arsize; i++) {
			ar[i] = sc.nextInt();
		}
//		int[] num = new int[5];
//		num[0] = 10;
//		num[1] = 20;
//		num[2] = 30;
//		num[3] = 40;
//		num[4] = 50;
		for (int i = 0; i < arsize; i++) {
			System.out.print(ar[i]);
		}

	}

}
