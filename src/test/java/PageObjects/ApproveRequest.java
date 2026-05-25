package PageObjects;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApproveRequest extends BasePage {

	public ApproveRequest (WebDriver driver)
	{
		super (driver);
	}
	@FindBy(xpath="//a[@title='Request']")
	WebElement Request;
	
	@FindBy(xpath="//a[text()='Request List']")
	WebElement RequestList;
	
	@FindBy(xpath="(//a[contains(@class,'LotIDColor')])[1]")
	WebElement TopRequest;
	
	@FindBy(xpath="//textarea[@id='remarks']")
	WebElement Remarks;
	
	@FindBy(xpath="//button[text()='Approved']")
	WebElement Approved;
	
	@FindBy(xpath="//button[text()='Reject']")
	WebElement Reject;
	
	public void Request()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		//Click the Request menu
		wait.until(ExpectedConditions.elementToBeClickable(Request)).click();
		
		//click the RequestList Element
		wait.until(ExpectedConditions.elementToBeClickable(RequestList)).click();
	}
	public void TopRequest()
	{
		TopRequest.click();
	}
	public void Remarks()
	{
		Remarks.click();
		Remarks.sendKeys("Sample is OK");
	}
	public void Approved()
	{
		Approved.click();
		driver.switchTo().alert().accept();
	}
	public void Reject()
	{
		Reject.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
