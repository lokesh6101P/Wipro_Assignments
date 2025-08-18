package com.wipro;
import static org.junit.Assert.*;

import org.junit.Test;

public class SuiteTest1 {

	public String message = "Rakesh";
	
	JUnitMessage junitMessage = new JUnitMessage(message);
	
	@Test(expected = ArithmeticException.class)
	public void devide() {
		int result = 10/0;
	}
	
	@Test
	public void testJunitMessage()
	{
		System.out.println("JUnit message is printing");
		junitMessage.printMessage();
		assertEquals(message,junitMessage.printMessage());
	}
	
	@Test
	public void testJUnitHiMessage()
	{
		message = "Hi!" + message;
		System.out.println("JUnit Hi Message is printing");
		assertEquals(message,junitMessage.printHiMessage());
		System.out.println("Suite Test 2 is successful" + message);
	}
}
