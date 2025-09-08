package com.bank.project;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		BankController controller = new BankController();
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("1.Open Account \n2.Show Account \n3.Deposit \n4.Withdraw \n5.Exist");
			System.out.println("Enter the Choice: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				Main.createAccount(controller, sc);
				break;
			case 2:
				Main.showAccount(controller, sc);
				break;
			case 3:
				System.out.println("Enter the Account Id: ");
				long id=sc.nextLong();
//				controller.depo(id, choice);
				System.out.println("Enter deposit amount: ");
				controller.deposit(id,sc.nextDouble());;
				break;
			case 4:
				System.out.println("Enter the account id: ");
				id=sc.nextLong();
				System.out.println("Enter the withdrawl amount: ");
				controller.withdraw(id,sc.nextDouble());
				break;
			case 5:
				System.out.println("Exiting the app");
				break;
			default:
				System.out.println("You have Entered Invalid Option");
			}
		} while (choice != 5);
	}
	

	private static void showAccount(BankController controller, Scanner sc) {
		System.out.println("enter the Account id: ");
		long id = sc.nextLong();
		controller.showAccount(id);

	}

	private static void createAccount(BankController controller, Scanner sc) {
		//account number
		System.out.println("enter the id for Account: ");
		long id = sc.nextLong();
		sc.nextLine();
		if(id<0) {
			System.out.println("invalid account number,try again");
			System.out.println("enter the id for Account: ");
			id = sc.nextLong();
		    sc.nextLine();//consume the line,occupy the line
		}
		//name
		System.out.println("enter the Account Holder Name: ");
		String name = sc.nextLine();

		if (name.matches("[a-zA-Z ]+")) {

			System.out.println(name);
		}
		else {
			System.out.println("Enter your name in string type");
			System.out.println("enter the Account Holder Name: ");
			name = sc.nextLine();
		}
		//deposit
		System.out.println("enter the Initial Deposit: ");
		double deposit = sc.nextDouble();
		controller.openAccount(id, name, deposit);

	}
}
                         
