package com.jdbc.data;
interface Bank{
	void deposit();
}
class BankManager{  //helper class
	static class SBI implements Bank{ //it is exposing so that iam making it nested class
		@Override
		public void deposit() {
			System.out.println("Amount deposited");
		}
	}
	public static SBI getBank() {  //helper method
		System.out.println(new SBI());
		return new SBI();
	}
}
public class UseAbstraction {

	public static void main(String[] args) {
		Bank bank=BankManager.getBank();
		bank.deposit();

	}

}
