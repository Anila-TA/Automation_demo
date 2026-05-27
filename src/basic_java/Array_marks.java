package basic_java;

import java.util.Scanner;

public class Array_marks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the count of marks:");
		int mark_count = sc.nextInt();
		int[] marks = new int[mark_count];
		System.out.println("Enter the marks:");

		for (int i = 0; i < mark_count; i++) {
			marks[i] = sc.nextInt();
		}
		int sum = 0;
		for (int i = 0; i < mark_count; i++) {
			sum = sum + marks[i];
		}
		System.out.println("Sum of marks: "+sum);
		int avg=0;
		avg=sum/mark_count;
		System.out.println("Average of marks: "+avg);
		
	}

}
