package com.wipro;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runners.Parameterized;

public class PrimeNumberCheckerTest {
	
	PrimeNumberChecker primeNumberChecker = new PrimeNumberChecker();
	
	/*public PrimeNumberCheckerTest(){
		
	}*/
	 

	  /* @Parameterized.Parameters
	   public static Collection primeNumbers() {
	      return Arrays.asList(new Object[][] {
	         { 2, true },
	         { 6, false },
	         { 19, true },
	         { 22, false },
	         { 23, true }
	      });
	   }*/
	 
	 @Parameterized.Parameters
	   public static Collection primeNumbers() {
	      return Arrays.asList(new Object[][] {
	         { 2, true },
	         { 19, true },
	         { 23, true }
	      });
	   }

	   // This test will run 4 times since we have 5 parameters defined
	   @Test
	   public void testPrimeNumberChecker() {
	      System.out.println("Parameterized Number is : " + 2);
	      assertEquals(true, 
	      primeNumberChecker.validate(2));
	   }
}	
