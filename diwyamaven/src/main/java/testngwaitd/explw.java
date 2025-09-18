package testngwaitd;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class explw {
	/*explicit wait: conditional synchronisation
	 * time limit is applicable for particular conditions
	 * 
	 * create an object for webdriver wait class
	 * pass driver instance and time limit as input
	 * call untill method
	 * call expected conditions 
	 *  *
	 *   code is correct: executes within time limit, it will proceed further
	 * code is wrong: it will wait for the completion of time limit, then it will throw up error
	 *  
	 * */
		
		
		@Test
		public void hs()
		{
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp\\Desktop\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			 ChromeDriver ob = new ChromeDriver();
			 ob.get("http://www.google.com");
			 WebDriverWait w= new WebDriverWait(ob,5);
			 //title
			// w.until(ExpectedConditions.titleIs("yahoo")); //5
			//w.until(ExpectedConditions.titleContains("oo"));//5
			 
			 //alert is present or not
			// w.until(ExpectedConditions.alertIsPresent()); //5
			 
			 //visibility of an element
			 // find the element, check its visibility in a single line
			// w.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Images")));
			 
			 // visibility of more elements 
			// w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.tagName("img")));
			 
			 //element is clickable or not
			 w.until(ExpectedConditions.elementToBeClickable(By.linkText("Gmail")));
			 ob.quit();
	}

}
