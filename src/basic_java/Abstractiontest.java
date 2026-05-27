package basic_java;

import java.util.Scanner;

abstract class Bank {
	abstract void accountdetails();

	abstract void balance();

	abstract void withdraw();

	abstract void deposit();
}

class ICICI extends Bank {

	int accNum;
	int balance = 100000;
	int withdraw;
	int deposit;
	Scanner sc = new Scanner(System.in);

	@Override
	void accountdetails() {
		System.out.println("Enter account number:");
		accNum = sc.nextInt();
		System.out.println("Account Details:" + "AccountNumber:" + accNum + "\n" + "Balance: " + balance);
	}

	@Override
	void balance() {
		System.out.println("Balance is :" + balance);

	}

	@Override
	void withdraw() {
		System.out.println("Enter withdrawal amount:");
		withdraw = sc.nextInt();
		if (withdraw > balance) {
			System.out.println("Insufficient Balance");
		} else {
			System.out.println("Withdrawal sucessfull");
			balance -= withdraw;
		}

	}

	@Override
	void deposit() {
		System.out.println("Enter deposit amount:");
		deposit = sc.nextInt();
		System.out.println("Deposit success");
		balance += deposit;
	}

}

public class Abstractiontest {

	public static void main(String[] args) {
		ICICI accnt = new ICICI();
		accnt.accountdetails();

		accnt.deposit();
		accnt.withdraw();
		accnt.balance();
	}

}
