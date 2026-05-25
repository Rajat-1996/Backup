package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBy;

public class SiteMaster extends BasePage {

	public SiteMaster (WebDriver driver)
	{
		super (driver);
	}
		
		@FindBy(xpath="//a[@title='Masters']")
		WebElement Masters;
		
		@FindBy (xpath="//a[@class='nav-link sub-Nav-a dropdown-item']")
		WebElement Site;
		
		@FindBy (xpath="//a[@title='Edit']")	 //Editing the old site name
		WebElement EditSite;
		
		@FindBy(xpath="//input[@name='site']")   //Enter new site name
		WebElement Sitename;
		
		@FindBy(xpath="//input[@id='active']")
		WebElement ActiveCheckBox;
		
		@FindBy(xpath="//button[@type='submit']")
		WebElement submit;
		
		//@FindBy (xpath="//")
		public void openSiteMaster() 
		 {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		        // Click Masters menu once
		        wait.until(ExpectedConditions.elementToBeClickable(Masters)).click();

		        // Click Site Master after menu opens
		        wait.until(ExpectedConditions.elementToBeClickable(Site)).click();
		  }
		public void EditSite(String Site) 
			{	
			 	EditSite.click();
				Sitename.clear();
				Sitename.sendKeys(Site);
			}
		/*public void EnterSite(String Site) 
			{	
			Sitename.sendKeys(Site);
			}*/
		public void ActiveCheckbox() {
		    if (!ActiveCheckBox.isSelected()) {
		        ActiveCheckBox.click();
		    }
		}
		//public void SaveButton()
		public void UpdateButton()
			{
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			 // Wait until button is clickable
			 wait.until(ExpectedConditions.elementToBeClickable(submit));
			submit.click();
			}
		
}

