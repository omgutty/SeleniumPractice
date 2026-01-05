package PracticetestNG;

import org.testng.annotations.Test;

public class test1class
{
	
	@Test(priority=1,description="description of test1")
	
	public void test1() {
		System.out.println("test 1 print");
	}
	
	@Test(priority=2,description="description of test2") 
	public void test2() {
		System.out.println("test 2 print");
	}
	@Test(priority=3,description="description of test3") 
	public void test3() {
		System.out.println("test 3 print");
	}
	@Test(priority=4,description="description of test4") 
	public void test4() {
		System.out.println("test 4 print");
	}
	@Test(priority=1,description="description of test5") 
	public void test5() {
		System.out.println("test 5 print");
	}
}
