//Create multiplication table of 6
package task1;

public class Q3 {

	public static void main(String[] args) {
		int num = 6, mul = 1;
		for (int i = 1; i <= 10; i++) {
			mul = i * num;
			System.out.println(i + " * " + num + " = " + mul);
		}

	}

}
