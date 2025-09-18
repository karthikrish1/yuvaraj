package l;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class kw {
	static Logger log= LogManager.getLogger(kw.class);
	@Test
	public void t1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver ob= new ChromeDriver();
		ob.get("https://www.letskodeit.com/practice");
		log.info("visited website");
		log.info("going to click n checkboxes");
		//another way
		List<WebElement> ele = ob.findElementsByXPath("//*[@name='cars' and @type='checkbox']");
		
		log.warn("check box may not be visible");
		for(WebElement x: ele)
		{
			if(x.isDisplayed())
			{
			x.click();
			}
		}
		Thread.sleep(3000);
		log.info("closing");
		ob.quit();
		
	}

}
