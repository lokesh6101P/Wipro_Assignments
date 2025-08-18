package com.wipro;
import org.junit.Test;

import static org.junit.Assert.*;

public class SuiteTest2 {

	@Test
	public void createAndSetName()
	{
		String expected = "Y";
		String actual = "Y";
		
		assertEquals(expected, actual);
		System.out.println("Suite Test 1 is successful" + actual);
	}
}
