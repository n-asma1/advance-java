package com.bank.project;

public class BankController {
	private BankAccountDAO dao = new BankAccountDAO();

	public void showAccount(long id) {
		BankAccountDTO account=dao.getAccount(id);
		System.out.println(account);
		
	}

	
	public void openAccount(long id, String name, double deposit) {
	
		
		BankAccountDTO account=new BankAccountDTO(id,name,deposit);
		dao.openAccount(account);
	}

	public void deposit(long id, double deposit) {

		BankAccountDTO acc=dao.getAccount(id);
		acc.setBalance(acc.getBalance()+deposit);
		dao.updateAcc(acc);
//		return dao.getAccount(id);
	}
	
	

	public void withdraw(long id, double withdraw) {
		BankAccountDTO acc=dao.getAccount(id);
		acc.setBalance(acc.getBalance()-withdraw);
		dao.updateAcc(acc);
		
	}

//	public void depo(long id, int choice) {
//		
//		
//	}
	
}


