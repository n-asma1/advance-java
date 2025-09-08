package com.bank.project;

public class BankAccountDTO {

		private long accountId;
	    public BankAccountDTO(long accountId, String accountHolderName, double balance) {
			super();
			this.accountId = accountId;
			this.accountHolderName = accountHolderName;
			this.balance = balance;
		}
		private String accountHolderName;
		private double balance;
		public long getAccountId() {
			return accountId;
		}
		public void setAccountId(long accountId) {
			this.accountId = accountId;
		}
		public String getAccountHolderName() {
			return accountHolderName;
		}
		public void setAccountHolderName(String accountHolderName) {
			this.accountHolderName = accountHolderName;
		}
		public double getBalance() {
			return balance;
		}
		public void setBalance(double balance) {
			this.balance = balance;
		}
		@Override
		public String toString() {
			return "BankAccountDTO [accountId=" + accountId + ", accountHolderName=" + accountHolderName + ", balance="
					+ balance + "]";
		}
		
	}

