package groups;

import org.testng.annotations.Test;

public class TestNGGroup {
	
	@Test (groups="Smoke")
	public void test1() {
		System.out.println("Test 1 smoke test");
	}
	
	@Test(groups="Smoke")
	public void test2() {
		System.out.println("Test 2 smoke test");
	}
	
	@Test(groups="Regression")
	public void test3() {
		System.out.println("Test 3 Regression test");
	}
	
	
	@Test(groups="Regression")
	public void test4() {
		System.out.println("Test 4 Regression test");
	}

}
