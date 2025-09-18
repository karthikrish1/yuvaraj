package testngdep;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class sel {

	ChromeDriver ob;
	@Test(priority=0, description="visiting",groups="U")
	public void visiting()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Desktop\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 ob= new ChromeDriver();
		ob.get("http://www.seleniumeasy.com");
	}
	
	@Test(priority=1, description="maximising",groups="U")
	public void max()
	{
		ob.manage().window().maximize();
	}
	
	@Test(priority=2, description="refreshing",groups="U",invocationCount=5)
	public void refresh() throws InterruptedException
	{
		ob.navigate().refresh();
		Thread.sleep(2000);
	}
	
	@Test(priority=3, description="clicking",dependsOnGroups="U")
	public void clicking()
	{
		ob.findElementByLinkText("Jenkins").click();
	}
	
	@Test(priority=4, description="closing",timeOut=3000,dependsOnGroups="U")
	public void closing() throws InterruptedException
	{
		Thread.sleep(2000);
		ob.quit();
	}
}
