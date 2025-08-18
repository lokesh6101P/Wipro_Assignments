package com.wipro;
import static org.junit.Assert.assertEquals;

import org.junit.Test;


public class CalculatoTest {
	
	Calculator cal = new Calculator();
	
	int additionResult = cal.add(12,23);
	int mulResult = cal.mul(2,3);
	
	@Test
	public void additionTest() {
		assertEquals(35,additionResult);
	}
	
	@Test
	public void mulTest() {
		assertEquals(6,mulResult);
	}

}
