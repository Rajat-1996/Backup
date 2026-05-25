package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Amazon_login extends BasePage {
	
	public Amazon_login (WebDriver driver)
	{
		super (driver);
	}
	@FindBy (xpath="//span[@id='nav-link-accountList-nav-line-1']")
	WebElement signin;
	
	@FindBy (xpath="//input[@id='ap_email_login']")
	WebElement Email;
	
	@FindBy (xpath="//input[@type='submit']")
	WebElement Submit;
	
	@FindBy (xpath="//input[@id='ap_password']")
	WebElement Password;
	
	@FindBy (xpath="//input[@id='signInSubmit']")
	WebElement SignInSubmit;
	
	
	public void clickHover()
	{
		signin.click();
	}
	
	public void EnterMobile()
	{
		this.Email.click();
		this.Email.sendKeys("8423904191");
	}
	
	public void Submit()
	{
		this.Submit.click();
	}
	
	public void password()
	{
		this.Password.click();
		this.Password.sendKeys("Rajat@07");
	}
	public void SignInSubmit()
	{
		this.SignInSubmit.click();
	}
	
	

}
