package ie.atu.dip;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AccountManagementTest {

	private AccountManagement accountManagement;
	private static List<String> list = new ArrayList<>();
	
	@BeforeAll
	static void startMessage(){
		System.out.println("Start of Account Management Tests");
		
	}
	
	@BeforeAll
	static void clearListBefore(){
		list.clear();
	}
	
	@AfterEach
	void tearDown() {
		accountManagement = null;
	}
	
	@BeforeEach
    void setUp() {
		accountManagement = new AccountManagement();
		accountManagement.addAccount("Alice", 1000.0);
		accountManagement.addAccount("John", 2000.0);
		accountManagement.addAccount("Jack", 3000.0);	}
	
	@ParameterizedTest
	@CsvSource({
		"Alice, true",
		"John, true",
		"Jack, true",
		"Jamie, false"
		
	})
	void testAccountLookUp(String accountHolder, boolean expectedResult) {
		UserAccount found = accountManagement.findAccount(accountHolder);
		if (expectedResult) {
			assertEquals(accountHolder, found.getAccountHolder());
		}else {
			assertNull(found);
		}
	}
	
	@Test
	void testNullAccount() {
		assertFalse(accountManagement.deposit(null, 500.0));
		assertFalse(accountManagement.withdraw(null, 500.0));
		assertNull(accountManagement.getBalance(null));
		
	}
	
	@Test
	void testZeroNegativeAmounts() {
		assertFalse(accountManagement.deposit("Alice", -100.0));
		assertFalse(accountManagement.withdraw("Alice", 0));
	
	}
	
	@ParameterizedTest
	@CsvSource({
		"Alice, 100.0, 1100.0",
		"John, 300.0, 2300.0",
		"Jack, 250.0, 3250.0",		
	})
	void testDeposit(String accountHolder, double depositAmount, double expectedBalance) {
		assertTrue(accountManagement.deposit(accountHolder, depositAmount));
		assertEquals(accountManagement.getBalance(accountHolder), expectedBalance);
	}
	
	@ParameterizedTest
	@CsvSource({
		"Alice, 100.0, true, 900.0, 5900.0",
		"John, 300.0, true, 1700.0, 5700.0",
		"Jack, 250.0, true, 2750.0, 5750.0",
		"Alice, 1500.0, false, 1000.0, 6000.0",
		"John, -50.0, false, 2000.0, 6000.0",
		"Jack, 0.0, false, 3000.0, 6000.0"
	})
	void testWithdrawal(String accountHolder, double withdrawalAmount, boolean expectedSuccess, double expectedBalance, double expectedTotalDeposits) {

		boolean withdrawStatus = accountManagement.withdraw(accountHolder, withdrawalAmount);

		assertEquals(expectedSuccess, withdrawStatus);
		assertEquals(expectedBalance, accountManagement.getBalance(accountHolder), 0.001);
		assertEquals(expectedTotalDeposits, accountManagement.getTotalDeposits(), 0.001);
	}
	
	@Test
	void testNullAccountHolderInListThrowsNullPointerException() {
		AccountManagement accountManagement = new AccountManagement();
		accountManagement.addAccount(null, 100.0);
		assertThrows(NullPointerException.class, () -> accountManagement.findAccount("Alice"));
	}
	

	@AfterAll
	static void clearListAfter(){
		list.clear();
	}
	

	@AfterAll
	static void endMessageLoan(){
		System.out.println("End of Account Management Tests");
	}

}
