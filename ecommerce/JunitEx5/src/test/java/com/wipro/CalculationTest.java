package com.wipro;
import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class CalculationTest {

	@BeforeClass
	public static void setUpBeforeClass() throws Exception
	{
		System.out.println("before class");
	}
	
	@Before
	public void setUp() throws Exception
	{
		System.out.println("before");
	}
	@After
	public void tearDown() throws Exception
	{
		System.out.println("after");
	}
	
	@AfterClass
	public static void tearDownAfterClass() throws Exception
	{
		System.out.println("after class");
	}
	
	@Test
	public void testFindMax()
	{
		System.out.println("test case find max number");
		assertEquals(4,Calculation.findMax(new int[] {1,3,4,2}));
		assertEquals(-1,Calculation.findMax(new int[] {-1,-12,-3,-4,-2}));
	}
	
	@Test
	public void testCube()
	{
		System.out.println("tast case cube");
		assertEquals(27,Calculation.cube(3));
	}
	
	@Test
	public void testReverseWord()
	{
		System.out.println("test case reverse word");
		assertEquals("madam",Calculation.reverseWord("madam"));
	}
	
	
}
