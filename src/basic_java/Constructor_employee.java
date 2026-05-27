package basic_java;

public class Constructor_employee {
	int empID;
	String empName;
	
	
	public  Constructor_employee(int empID,String empName) {//constructor
		this.empID=empID;
		this.empName=empName;
	}
	
	public void prtDtls() {
		System.out.println(empID+empName);
	}

	public static void main(String[] args) {
		Constructor_employee emp1 = new Constructor_employee(1, "Anila");
				emp1.prtDtls();
	}

}
