package basic_java;
//encapsulation wrapping up of data - uses getter and setter methods
class Testing{
	private int stAge;
	private String stName;
	
	public int getStAge() {
		return stAge;
	}
	public void setStAge(int stAge) {
		this.stAge = stAge;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
}

public class Encapsulationtest {

	public static void main(String[] args) {
		Testing ob = new Testing();
		ob.setStAge(20);
		System.out.println(ob.getStAge());
	}

}
