package testngasserts;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGAssert2 
{
	
	@Test
	public void testAssert1()
	{
		System.out.println("**** Starting Test ****");
		
		int actual=12; // from script
		
		int expected=10; // manual test
		
		SoftAssert sAssert=new SoftAssert();
		
		sAssert.assertEquals(actual, expected);
		
		sAssert.assertEquals("Selenium", "Java");
		
		sAssert.assertTrue("Selenium".startsWith("SE"));
		
		sAssert.assertTrue("Java".endsWith("va"));
		
		System.out.println("**** Ending Test ****");
		
		sAssert.assertAll();
		
	}

}
