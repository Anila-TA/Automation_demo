package basic_java;

public class Reverse_number {

	public static void main(String[] args) {
		int num = 123, rem = 0, rev = 0;

		while (num > 0) {
			rem = num % 10;
			num = num / 10;
			rev = rev * 10 + rem;
		}
		System.out.println(rev);

	}

}
