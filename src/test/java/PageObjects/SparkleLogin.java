package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SparkleLogin extends BasePage {

	public SparkleLogin(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//input[@id='UserID']")
	WebElement username;
	
	@FindBy (xpath="//input[@id='Password']")
	WebElement password;
	
	@FindBy (xpath="//button[@type='submit']")
	WebElement login;
	
	@FindBy (xpath="//a//img[@src='/Images/Icon/NPILabTest.png']")
    WebElement img;
	
	public void setUsername(String Username)
	{
		username.sendKeys(Username);
	}
	public void setPassword(String Password)
	{
		password.sendKeys(Password);
	}
	public void clickSubmit()
	{
		login.click();
	}
	public void clickimage()
	{
		img.click();
	}
	
	//verification
	public boolean isLoginsuccessful()
	{
		try
		{
			return img.isDisplayed();
		}
		catch (Exception e)
		{
			return false;
		}
	}
	
}
	

