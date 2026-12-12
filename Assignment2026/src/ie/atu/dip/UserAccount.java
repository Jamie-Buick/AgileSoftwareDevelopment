package ie.atu.dip;

public class UserAccount {


	// Represents a single bank account with account holder name, balance, and loan amount
	private String accountHolder; // Name of the account holder
	private double balance;       // Current account balance
	private double loan;          // Outstanding loan amount

	// Constructor to create a new account
	public UserAccount(String accountHolder, double balance) {
		if (balance < 0) {
			throw new IllegalArgumentException("Initial balance cannot be negative");
		}
		this.accountHolder = accountHolder;
		this.balance = balance;
		this.loan = 0;
	}

	/**
	 * Gets the account holder name.
	 * @return accountHolder The name of the account holder.
	 */   
	public String getAccountHolder() {
		return accountHolder;
	}

	/**
	 * Gets the balance of the account.
	 * @return balance The balance of the account.
	 */    
	public double getBalance() {
		return balance;
	}

	/**
	 * Gets the loan amount of the account.
	 * @return loan The loan amount of the account.
	 */ 
	public double getLoan() {
		return loan;
	}

	/**
	 * Method to deposit money into the account by adding to balance variable.
	 * @return void
	 */ 
	public void deposit(double amount) {
		balance += amount;
	}

	/**
	 * Method to withdraw money from the account (only if the balance is sufficient).
	 * @param amount The amount to withdraw from the account.
	 * @return true if withdrawal accepted otherwise, false.
	 */ 
	// Method to withdraw money from the account (only if balance is sufficient)
	public boolean withdraw(double amount) {
		if (amount > balance) return false; // Insufficient funds
		balance -= amount;
		return true;
	}
	
	/**
	 * Method to Approve a loan for the account
	 * @return void
	 */ 
	// Method to approve a loan for the account
	public void approveLoan(double amount) {
		loan += amount;
	}

	/**
	 * Method to repay a part of the loan (only if amount <= loan)
	 * @param amount The amount to repay on the loan.
	 * @return true if re-payment was successfully otherwise false.
	 */ 
	public boolean repayLoan(double amount) {
		if (amount > loan) return false; // Repayment exceeds loan
		loan -= amount;
		return true;
	}


}




