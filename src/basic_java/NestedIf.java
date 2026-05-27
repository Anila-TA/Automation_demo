package basic_java;

public class NestedIf {

	public static void main(String[] args) {
		int age = 20, weight = 56;
		if (age >= 18) {
			if (weight >= 50) {
				System.out.println("Eligible for Blood Donation");
			} else {
				System.out.println("Under weight");
			}
		} else {
			System.out.println("Not eligible for Blood Donation");
		}

	}

}
