package basic_java;

public class While_loop {

	public static void main(String[] args) {
//		int i =1;
//		while (i<=10) {
//			System.out.println(i);
//			i++;
//		}
		int num = 2312;
		int count = 0;
		while (num > 0) {
			num = num / 10;
			count++;

		}
		System.out.println("Count of digits: " + count);
	}
}
