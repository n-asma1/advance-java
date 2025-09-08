package com.bank.project;
import java.util.*;
public class BankAccountDAO {
	private Map<Long, BankAccountDTO> accountMap = new HashMap<>() ;

	public void openAccount(BankAccountDTO account) {
		accountMap.put(account.getAccountId(),account);
		System.out.println("A new account is created");
		
	}

	public BankAccountDTO getAccount(long id) {
		
		return accountMap.get(id);
	}

	//DAO class method
	public void updateAcc(BankAccountDTO acc) {
		accountMap.put(acc.getAccountId(), acc);
		System.out.println("After deposit new balance: "+acc.getBalance());
		
	}
	
	
	
}

