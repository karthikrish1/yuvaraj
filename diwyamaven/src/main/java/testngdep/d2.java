package testngdep;

import org.testng.annotations.Test;

public class d2 {

	
	@Test(priority=0,groups="J")
	public void v1()
	{
		System.out.println("test case1 ");
	}
	
	@Test(priority=1,groups="J")
	public void v2()
	{
		System.out.println("testcase2");
	}
	
	@Test(priority=2, dependsOnGroups="J")
	public void m()
	{
		System.out.println("m");
	}
}
