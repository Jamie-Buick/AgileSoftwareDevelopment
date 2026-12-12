package ie.atu.dip;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoanManagementTest {

	private AccountManagement accountManagement;
    private LoanManagement loanManagement;
	
    @BeforeAll
	static void startMessage(){
		System.out.println("Start of Loan Management Tests");
	}
	
   
	@BeforeEach
    void setUp() {
		accountManagement = new AccountManagement();
		accountManagement.addAccount("Alice", 1000.0);
		accountManagement.addAccount("John", 2000.0);
		accountManagement.addAccount("Jack", 3000.0);
		loanManagement = new LoanManagement(accountManagement);
		
	}
	
	@Test
	void testNullAccount() {
		assertFalse(loanManagement.approveLoan(null, 500.0));
		assertFalse(loanManagement.repayLoan(null, 500.0));
		assertNull(loanManagement.getLoan(null));
	}
	
	@Test
	void testNullZeroNegativeAmounts() {
		assertFalse(loanManagement.approveLoan("Alice", -100.0));
		assertFalse(loanManagement.repayLoan("Alice", -100.0));
		assertNull(loanManagement.getLoan(null));
	}
	
	
	@ParameterizedTest
	@CsvSource({
		"Alice, 5000.0",
		"John, 250.0",
		"Jack, 800.0"
		
	})
	void testSimpleApproveLoan(String accountHolder, double loanAmount) {
		boolean approved = loanManagement.approveLoan(accountHolder, loanAmount);
		assertTrue(approved);
	}
	


	@Test
	void testLoanDrainTotalDeposits() {
		// Total deposits at 6000
		assertTrue(loanManagement.approveLoan("Alice", 5000.0));
		assertEquals(1000.0, accountManagement.getTotalDeposits());
		
		// Total deposits at 1000
		assertFalse(loanManagement.approveLoan("John", 1500.0));
		assertEquals(1000.0, accountManagement.getTotalDeposits());
		
		// Total deposits at 1000
		assertTrue(loanManagement.approveLoan("Jack", 1000.0));
		assertEquals(0.0, accountManagement.getTotalDeposits());
	}
	
	
	@ParameterizedTest
	@CsvSource({
		"Alice, 500.0, 250.0, 250.0, 5750.0 ",
		"John, 1500.0, 500.0, 1000.0, 5000.0",
		"Jack, 1000.0, 100.0, 900.0, 5100.0 "
		
	})
	void testSimpleRepayLoan(String accountHolder, double loanAmount, double repaymentAmount, double remainingBalanace, double totalDeposits) {
		assertTrue(loanManagement.approveLoan(accountHolder, loanAmount));
		assertTrue(loanManagement.repayLoan(accountHolder, repaymentAmount));
		
		assertEquals(remainingBalanace, loanManagement.getLoan(accountHolder));
		assertEquals(totalDeposits, accountManagement.getTotalDeposits());

	}
	
	@Test
	void testRepaymentExceedsBalance() {
		assertTrue(loanManagement.approveLoan("Alice", 5000.0 ));		
		assertFalse(loanManagement.repayLoan("Alice", 6500.0));
	}
	
	@Test
	void testNullAccountManagementThrowsNullPointerException() {
		LoanManagement loanManagement = new LoanManagement(null);
		assertThrows(NullPointerException.class, () -> loanManagement.approveLoan("Alice", 100.0));
	}
	
	


	@AfterAll
	static void endMessage(){
		System.out.println("End of Loan Management Tests");
	}



}
