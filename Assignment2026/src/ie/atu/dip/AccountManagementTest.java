package ie.atu.dip;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AccountManagementTest {

	private AccountManagement accountManagement;

	
	@BeforeAll
	static void startMessage(){
		System.out.println("Start of Account Management Tests");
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
	void testAccountLoopUp(String accountHolder, boolean expectedResult) {
		UserAccount found = accountManagement.findAccount(accountHolder);
		if (expectedResult) {
			assertEquals(accountHolder, found.getAccountHolder());
		}else {
			assertNull(found);
		}
	}
	

	

	
	
	

	@AfterAll
	static void endMessageLoan(){
		System.out.println("End of Account Management Tests");
	}

}
