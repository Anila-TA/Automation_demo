package basic_java;

public class BankConstructor {
	int accno;
	String holder;
	int balance;
	
	public BankConstructor(int accno,String holder,int balance) {
		this.accno=accno;
		this.holder=holder;
		this.balance=balance;
	}
	public void accountDetails() {
		System.out.println(accno+" "+holder+" "+balance);
	}
	public static void main(String[] args) {
		BankConstructor ac1= new BankConstructor(101, "Anila", 500);
		ac1.accountDetails();
		
		BankConstructor ac2= new BankConstructor(102, "Anit", 900);
		ac2.accountDetails();
		
		BankConstructor ac3= new BankConstructor(103, "Ajin", 700);
		ac3.accountDetails();

	}

}
