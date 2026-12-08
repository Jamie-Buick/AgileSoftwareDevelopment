package ie.atu.dip;


import java.util.ArrayList;
import java.util.List;

/**
 * This program simulates a simple banking application. It allows:
 * - Adding new accounts with an initial deposit.
 * - Depositing and withdrawing money from accounts.
 * - Approving and repaying loans for account holders.
 * - Tracking the total deposits available in the bank.
 * 
 * The program uses a list of Account objects to manage account data.
 */
public class BankingApp {
	
	private AccountManagement accountManagement;
	private LoanManagement loanManagement;
		
	public static void main(String[] args) {
	    // Create a new banking application instance
	    BankingApp bank = new BankingApp();
	   

	    // Add accounts
	    bank.accountManagement.addAccount("Alice", 1000);
	    bank.accountManagement.addAccount("Bob", 500);

	    // Test deposits
	    System.out.println("Depositing 200 to Alice: " + bank.accountManagement.deposit("Alice", 200)); // Should return true
	    System.out.println("Alice's balance: " + bank.accountManagement.getBalance("Alice")); // Should be 1200

	    // Test withdrawals
	    System.out.println("Withdrawing 300 from Bob: " + bank.accountManagement.withdraw("Bob", 300)); // Should return true
	    System.out.println("Bob's balance: " + bank.accountManagement.getBalance("Bob")); // Should be 200

	    
	    
	    // Test loan approval
	    System.out.println("Approving a loan of 400 for Alice: " + bank.loanManagement.approveLoan("Alice", 400)); // Should return true
	    System.out.println("Alice's loan: " + bank.loanManagement.getLoan("Alice")); // Should be 400

	    // Test loan repayment
	    System.out.println("Repaying 200 of Alice's loan: " + bank.loanManagement.repayLoan("Alice", 200)); // Should return true
	    System.out.println("Alice's remaining loan: " + bank.loanManagement.getLoan("Alice")); // Should be 200

	    // Check total deposits in the bank
	    //System.out.println("Total deposits in the bank: " + bank.accountManagement.getTotalDeposits());
	
	}
	
	
  
    // Constructor to initialize the banking application
    public BankingApp() {
	    this.accountManagement = new AccountManagement();
	    this.loanManagement = new LoanManagement(accountManagement);

    }
    
}



    
