package testngdep;

import org.testng.annotations.Test;

public class d1 {
	
	//dpendsOnMEthods; create connection between test cses
	
	@Test(priority=0)
	public void visiting()
	{
		System.out.println("visiting ");
	}
	
	@Test(priority=1, dependsOnMethods="visiting")
	public void lg()
	{
		System.out.println("login");
	}

}

//visiting: pass lg: run
// visiting: fail  lg: skip
