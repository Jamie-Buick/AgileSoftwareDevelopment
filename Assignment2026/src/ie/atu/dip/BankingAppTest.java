package ie.atu.dip;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class BankingAppTest {

	
	private AccountManagement accountManagement;
	private LoanManagement loanManagement;
	
	@BeforeAll
	static void startMessage(){
		System.out.println("Start of Account Management Tests");
	}

		
	@Test
	@Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
	void testMainRunsWithoutError() {
		assertDoesNotThrow(() -> BankingApp.main(new String[]{}));
	}
	
	

	@AfterAll
	static void endMessageLoan(){
		System.out.println("End of Account Management Tests");
	}


}
