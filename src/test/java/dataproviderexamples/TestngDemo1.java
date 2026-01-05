package dataproviderexamples;

import org.testng.annotations.Test;

public class TestngDemo1 
{	
	@Test(invocationCount = 5)
	public void test1()
	{
		System.out.println("Running Test");
	}

}
