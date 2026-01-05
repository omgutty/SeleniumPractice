package PracticetestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PracticeAssertion {
	
	
	@Test (priority=1,groups="smoke",description="test of login",enabled=false)
	public void Login() {
		
		System.out.println("*******Login START*******");
		
		int a=1;
		int e=10;
		
		Assert.assertEquals(a, e);
		
		
		System.out.println("********Login END*******");
	}
	
	@Test  (priority=2,groups="smoke",description="test of Logout",enabled=true)
	public void verifytitle() {
		
		System.out.println("*******verifytitle START*******");
		
		boolean status= false;
		
		Assert.assertFalse(status,"***assert false failed**** ");
		
		System.out.println("********verifytitle END*******");// it will not print 
	}
	
	@Test  (priority=3,groups="smoke",description="test of Logout",enabled=true)
	public void verifylabel() {
		
		System.out.println("*******verifylabel START*******");
		
		SoftAssert softA= new SoftAssert();
		softA.assertEquals("OMG","OM");
		softA.assertTrue("Selenium".contains("e"));
		softA.assertTrue("Selenium".startsWith("S"));
		
		System.out.println("********verifylabel END*******");// it will not print 
	}
	
	@Test  (priority=4,groups="smoke",description="test of Logout",enabled=false ,dependsOnMethods = "Login")
	public void Logout() {
		
		System.out.println("*******Logout START*******");
		
		boolean status= true;
		
		Assert.assertTrue(status,"assert true pass ");
		
		System.out.println("********Logout END*******");
	}
}
