package ie.atu.dip;

import java.util.ArrayList;
import java.util.List;

public class AccountManagement {

	// List to store all accounts in the banking application
    private List<UserAccount> accounts;
    private double totalDeposits; // Tracks total deposits in the bank

    
    public AccountManagement() {
        this.accounts = new ArrayList<>();
        this.totalDeposits = 0;
    }
	
    /**
     * Helper method to find an account by account holder's name.
     * @param accountHolder The name of the account holder.
     * @return The Account object if found, otherwise null.
     */
    public UserAccount findAccount(String accountHolder) {
        for (UserAccount account : accounts) {
            if (account.getAccountHolder().equals(accountHolder)) {
                return account;
            }
        }
        return null;
    }

    /**
     * Adds a new account with an initial deposit.
     * @param accountHolder The name of the new account holder.
     * @param initialDeposit The initial deposit amount.
     */
    public void addAccount(String accountHolder, double initialDeposit) {
        accounts.add(new UserAccount(accountHolder, initialDeposit));
        //totalDeposits += initialDeposit;
        setTotalDeposits(true, initialDeposit);
    }

    /**
     * Deposits money into an account.
     * @param accountHolder The name of the account holder.
     * @param amount The deposit amount.
     * @return True if the deposit is successful, otherwise false.
     */
    public boolean deposit(String accountHolder, double amount) {
        UserAccount account = findAccount(accountHolder);
        if (account == null || amount <= 0) return false;
        account.deposit(amount);
        //totalDeposits += amount;
        setTotalDeposits(true, amount);
        return true;
    }

    /**
     * Withdraws money from an account.
     * @param accountHolder The name of the account holder.
     * @param amount The withdrawal amount.
     * @return True if the withdrawal is successful, otherwise false.
     */
    public boolean withdraw(String accountHolder, double amount) {
        UserAccount account = findAccount(accountHolder);
        if (account == null || amount <= 0) return false;
        if (account.withdraw(amount)) {
            //totalDeposits -= amount;
        	setTotalDeposits(false, amount);
            return true;
        }
        return false;
    }
    
    /**
     * Gets the balance of a specific account holder.
     * @param accountHolder The name of the account holder.
     * @return The balance if the account exists, otherwise null.
     */
    public Double getBalance(String accountHolder) {
        UserAccount account = findAccount(accountHolder);
        return account != null ? account.getBalance() : null;
    }
    
    
    /**
     * Gets the total deposits available in the bank.
     * @return The total deposits.
     */
    public double getTotalDeposits() {
        return totalDeposits;
    }
    
    /**
     * Sets the total deposits available in the bank.
     * @param add True to add, False to subtract to/ from totalDeposits.
     * @param amount The value to add or subtract from deposits.
     */
    public void setTotalDeposits(boolean add, double amount) {
		if(add) {
			totalDeposits += amount;
		}else {
			totalDeposits -= amount;
		}
    		
    }
}
