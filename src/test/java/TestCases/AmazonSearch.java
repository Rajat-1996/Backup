package TestCases;

import java.time.Duration;
import java.util.ArrayList;

import org.testng.annotations.Test;

import TestBase.BaseClass;

public class AmazonSearch {
	
	public class Amazon_Search extends BaseClass{
		@Test
		public void AmazonSearch() throws InterruptedException {
			
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		PageObjects.Amazon_login Al=new PageObjects.Amazon_login(driver);
		Al.clickHover();
		Al.EnterMobile();
		Al.Submit();
		Al.password();
		Al.SignInSubmit();
		
		
		PageObjects.AmazonSearch As=new PageObjects.AmazonSearch(driver);
		
		As.ProductSearch();
		As.searchbar();
		As.CountProducts();
		As.ProductSelect();
		Thread.sleep(3000);// wait to switch in new tab
		ArrayList<String> tab = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tab.get(1));
		As.Viewcart();
		As.Add2Cart();
		As.CheckBox();
		As.Proceed();
		As.ChangeAddress();
		driver.manage().timeouts().;
		As.SelectAddress();  // use stale element
		
		Thread.sleep(3000);// wait to switch in new tab
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		
		As.Deliver();
		
		Thread.sleep(5000);
		driver.quit();
		
		
		}	
	}
	
	
	
	
	

}
