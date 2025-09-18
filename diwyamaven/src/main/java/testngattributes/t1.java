package testngattributes;

import org.testng.annotations.Test;

public class t1 {
	
	/*testng : test next generation
	 * inspired from junit
	 * testing framework
	 * annotations, assertions, parallel execution, suite execution
	 * automatic report generation
	 * test case 
	 *    nonstatic
	 *    @Test
	 *    default order: albhabetical order 
	 * 
	 * priority:   arrange the test case in a particular order 
	 * description: adding infm about 
	 *  
	 * groups     : group the test cases
	 * invocationcount : run the same test case for multiple time  
	 * enabled=false : disabling/ignoring 
	 * timeout
	 * */
	
	@Test(priority=0,description="ONE",groups="L", invocationCount=5,enabled=false)
	public void n1()
	{
		System.out.println("Test case 1");
	}
	
	@Test(priority=1,groups="L")
	public void ab()
	{
		System.out.println("Test case 2");
	}
	
	@Test(priority=2,description="LAST",groups="K")
	public void n2()
	{
		System.out.println("Test case 3");
	}

}
