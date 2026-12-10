package ie.atu.dip;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;



@Suite
@SelectClasses({
	BankingAppTest.class,
	UserAccountTest.class,
	AccountManagementTest.class,
	LoanManagementTest.class,
	
	
})



class RunnerTest {


}
