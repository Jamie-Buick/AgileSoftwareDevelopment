package ie.atu.dip;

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
	
	
	
	
	@AfterAll
	static void endMessage(){
		System.out.println("End of Loan Management Tests");
	}



}
