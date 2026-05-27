package basic_java;

class Member {
	String name;
	int age;
	long phoneno;
	String address;
	int salary;

	public void printDetails() {
		System.out.println("Details");
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Phoneno.: " + phoneno);
		System.out.println("Address: " + address);
		System.out.println("Salary: " + salary);
	}
}

class Employee extends Member {
	String spec;
}

class Manager extends Member {
	String department;
}

public class Inheritancetesttwo {

	public static void main(String[] args) {
		Employee ob = new Employee();
		System.out.println("Member Specialization: " + (ob.spec = "tester"));
		Manager obj = new Manager();
		System.out.println("Departments: " + (obj.department = "testing"));
		obj.name = "Anila";
		obj.age = 26;
		obj.phoneno = 28373737;
		obj.address = "tharayil";
		obj.salary = 367277;
		obj.printDetails();

	}

}
