package ie.atu.dip;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UserAccountTest {

	private UserAccount account;
	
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
	
	@Test
	void testSuccessfulRepayLoan() {
		account.approveLoan(1000.0);
		boolean replayementStatus = account.repayLoan(500.0);
		assertTrue(replayementStatus);
		assertEquals(500.0, account.getLoan());
	}
	
	
	@Test
	void testUnsuccessfulRepayLoan() {
		account.approveLoan(1000.0);
		boolean replayementStatus = account.repayLoan(1250.0);
		assertFalse(replayementStatus);
		assertEquals(1000.0, account.getLoan());
	}


}
