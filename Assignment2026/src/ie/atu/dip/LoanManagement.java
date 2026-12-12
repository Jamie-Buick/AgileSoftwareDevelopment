package ie.atu.dip;

import java.util.ArrayList;

public class LoanManagement {

	private AccountManagement accountManagement;
	
	public LoanManagement(AccountManagement accountManagement) {
        this.accountManagement = accountManagement;
    }
	

	/**
     * Approves a loan for an account holder.
     * @param accountHolder The name of the account holder.
     * @param loanAmount The loan amount.
     * @return True if the loan is approved, otherwise false.
     */
    public boolean approveLoan(String accountHolder, double loanAmount) {
        UserAccount account = accountManagement.findAccount(accountHolder);
        if (account == null || loanAmount <= 0 || loanAmount > accountManagement.getTotalDeposits()) { // refactored this to not allow loans of zero or negative value.
            return false;
        }
        account.approveLoan(loanAmount);
        //totalDeposits -= loanAmount;
        accountManagement.setTotalDeposits(false, loanAmount);
        return true;
    }

    /**
     * Repays a part of the loan for an account holder.
     * @param accountHolder The name of the account holder.
     * @param amount The repayment amount.
     * @return True if the repayment is successful, otherwise false.
     */
    public boolean repayLoan(String accountHolder, double amount) {
        UserAccount account = accountManagement.findAccount(accountHolder);
        if (account == null || amount <= 0) return false;
        if (account.repayLoan(amount)) {
            //totalDeposits += amount;
        	accountManagement.setTotalDeposits(true, amount);
            return true;
        }
        return false;
    }

 
    /**
     * Gets the loan amount of a specific account holder.
     * @param accountHolder The name of the account holder.
     * @return The loan amount if the account exists, otherwise null.
     */
    public Double getLoan(String accountHolder) {
        UserAccount account = accountManagement.findAccount(accountHolder);
        return account != null ? account.getLoan() : null;
    }
    
    
}


