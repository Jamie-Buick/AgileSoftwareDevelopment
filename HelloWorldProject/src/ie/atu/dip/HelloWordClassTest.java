package ie.atu.dip;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.concurrent.TimeUnit;



class HelloWordClassTest {

	public static HelloWorldClass helloWorldClass;
	
	@ParameterizedTest
	@ValueSource(strings = {"Hello", "World"})
	public void MyParameterizedTest(String message) {
		assertNotNull(message);
	}
	
	@ParameterizedTest
	@CsvSource({"Hello, 5", "World, 5", "test, 4"})
	public void MySecondParameterizedTest(String word, int length) {
		assertEquals(word.length(), length);
	}
	
	
	@BeforeAll
	public static void SetUp() {
		helloWorldClass = new HelloWorldClass();
	}
	
	@Test
	public void MyException() {
		assertThrows(ArithmeticException.class, () -> {
			int j = 1/0;
		});
	}
	
	@Test
	public void MySecondException() {
		assertThrows(NullPointerException.class, () -> {
			String strTest = null;
			if(strTest == null) {
				throw new NullPointerException("String cant be null");
			}
		});
	}
	
	
	
	
	@Test
	@Timeout (value = 50, unit = TimeUnit.MILLISECONDS)
	void SayHello() {
		String strActualResult = helloWorldClass.SayHello();
		
		assertEquals("Hello", strActualResult);

	}
	
	//@Disabled
	@Test
	void SayBye() {
		String strActualResult = helloWorldClass.SayBye();
		
		assertEquals("Bye", strActualResult);

	}

}
