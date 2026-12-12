package ie.atu.dip;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class UserAccountTest {

	private UserAccount account;
	
	@BeforeAll
	static void startMessage(){
		System.out.println("Start of User Account Tests");
	}
	
	@BeforeEach
    void setUp() {
        account = new UserAccount("Alice", 200.0);
	}
	
	@Test
	void testGetAccountHolder() {
		assertEquals("Alice", account.getAccountHolder());
	}
	
	
	@Test
	void testGetBalance() {
		assertEquals(200.0, account.getBalance());
	}
	
	@Test
	void testGetLoan() {
		account.approveLoan(1000.0);
		assertEquals(1000.0, account.getLoan());
		
	}

	@Test
	void testSimpleDeposit() {
		account.deposit(300.0);
		assertEquals(500.0, account.getBalance());
	}
	
	@Test
	void testSuccessfulWithdrawl() {
		boolean withdrawlStatus = account.withdraw(50.0);
		assertTrue(withdrawlStatus);
		assertEquals(150.0, account.getBalance());
	}
	
	@Test
	void testUnsuccessfulWithdrawl() {
		boolean withdrawlStatus = account.withdraw(300.0);
		assertFalse(withdrawlStatus);
		assertEquals(200.0, account.getBalance());
	}
	
	@ParameterizedTest
	@CsvSource({
		"50.0, true, 150.0",
		"200.0, true, 0.0",
		"250.0, false, 200.0"
	})
	void testDifferentWithdraws(double withdrawlAmount, boolean expectedStatus, double expectedBalance) {
		boolean withdrawlStatus = account.withdraw(withdrawlAmount);
		assertEquals(withdrawlStatus, expectedStatus);
		assertEquals(expectedBalance, account.getBalance());
	}

	
	@Test
	void testSuccessfulRepayLoan() {
		account.approveLoan(1000.0);
		boolean repayementStatus = account.repayLoan(500.0);
		assertTrue(repayementStatus);
		assertEquals(500.0, account.getLoan());
	}
	
	
	@Test
	void testUnsuccessfulRepayLoan() {
		account.approveLoan(1000.0);
		boolean replayementStatus = account.repayLoan(1250.0);
		assertFalse(replayementStatus);
		assertEquals(1000.0, account.getLoan());
	}
	
	@Test
	void testNegativeBalanceThrowsIllegalArgumentException() {
		assertThrows(IllegalArgumentException.class, () -> new UserAccount("Alice", -50.0));
	}
	
	@AfterAll
	static void endMessage(){
		System.out.println("End of User Account Tests");
	}


}
