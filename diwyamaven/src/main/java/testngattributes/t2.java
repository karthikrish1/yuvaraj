package testngattributes;

import org.testng.annotations.Test;

public class t2 {
	
	//timeout: provide time limit for test case 
	
	@Test(timeOut=2000)
	public void t3() throws InterruptedException
	{
		Thread.sleep(3000);
		System.out.println("hi");
	}

}
