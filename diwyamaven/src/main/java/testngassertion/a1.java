package testngassertion;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(testnglistener.v1.class)
public class a1 {

	// take screenshot and store in a file 
	// add a jar=> apache directory studio common io
	//FileUtils=>cpy file  
	@Test
	public void hs() throws IOException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Desktop\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 ChromeDriver ob = new ChromeDriver();
		 ob.get("http://www.google.com");
		 ob.findElementByLinkText("Gmail").click();
		File f = ob.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(f, new File("C:\\Users\\hp\\eclipse-workspace\\diwyamaven\\src\\main\\java\\testngassertion\\a.png"));
		 ob.quit();
	}

}
