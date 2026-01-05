package testngasserts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssert 
{
	
	@Test
	public void testAssert1()
	{
		System.out.println("**** Starting Test ****");
		
		int actual=11; // from script
		
		int expected=10; // manual test
		
		Assert.assertEquals(actual, expected,"Values Did Not Match");
		
		System.out.println("**** Ending Test ****");
		
		
	}
	
	@Test
	public void testAssert2()
	{
		boolean status=false; // actual
	
		Assert.assertTrue(status,"Status mismatch");
		
		
	}
	
	@Test
	public void testAssert3()
	{
		boolean status=true; // actual
		
		Assert.assertFalse(status,"Status mismatch");
		
	}

}
