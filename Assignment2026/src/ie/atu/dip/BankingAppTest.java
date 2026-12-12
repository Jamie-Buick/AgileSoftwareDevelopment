package ie.atu.dip;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BankingAppTest {

	@Test
	void testMainRunsWithoutError() {
		assertDoesNotThrow(() -> BankingApp.main(new String[]{}));
	}

}
