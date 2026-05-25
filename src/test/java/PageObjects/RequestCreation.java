package PageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RequestCreation extends BasePage {
	
	public RequestCreation (WebDriver driver)
	{
		super (driver);
	}

	@FindBy(xpath="//a[@title='Request']")
	WebElement Request;
	
	@FindBy(xpath="//a[text()='Request Creation']")
	WebElement RequestCreation;
	
	@FindBy(xpath="//select[@id='siteId']")
	WebElement Site;
	
	@FindBy(xpath="//select[@id='productCategoryId']")
	WebElement ProductCategory;
	
	@FindBy(xpath="//select[@id='reasonForRequestId']")
	WebElement ReasonForRequest;
	
	@FindBy(xpath="//select[@id='sampleId']")
	WebElement Sample;
	
	@FindBy(xpath="//input[@name='numberOfSample']")
	WebElement NumberOfSample;
	
	@FindBy(xpath="//input[@id='sampleRetentionDate']")
	WebElement SampleRetention;
	
	@FindBy(xpath="//input[@id='detailedPurposeofRequest']")
	WebElement DetailPurpose;
	
	@FindBy(xpath="//select[@id='cardbodyId']")
	WebElement CardBody;
	
	@FindBy(xpath="//select[@id='moduleId']")
	WebElement Module;
	
	@FindBy(xpath="//select[@id='glueTapeId']")
	WebElement GlueTape;
	
	@FindBy(xpath="//select[@id='inlayId']")
	WebElement Inlay;
	
	@FindBy(xpath="//button[text()='Add Test']")
	WebElement AddTest;
	
	@FindBy(xpath="//div[@class=' css-1xc3v61-indicatorContainer']")
	WebElement Icon;
	
	@FindBy(xpath="//div[@class=' css-1xc3v61-indicatorContainer']")
	WebElement check;
	//span[@ class=" css-1u9des2-indicatorSeparator"]
	public void Request()
	{
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		//Click the Request menu
		wait.until(ExpectedConditions.elementToBeClickable(Request)).click();
		
		//click the RequestList Element
		wait.until(ExpectedConditions.elementToBeClickable(RequestCreation)).click();
	}
	public void Site()
	{
		Select select = new Select(Site);
		select.selectByVisibleText("IDEMIA INDIA - Factory MU");
	}
	public void ProductCategory()
	{
		Select select=new Select(ProductCategory);
		select.selectByIndex(1);
	}
	public void SelectReasonForRequest(String Option)
	{
		Select select =new Select(ReasonForRequest);
		select.selectByVisibleText("Dual Card (DICC) - Inlays / Antenna");
	}
	public void Sample()
	{
		Select select =new Select(Sample);
		select.selectByIndex(1);
	}
	public void sampleRetention()
	{
		SampleRetention.click();
		
		
List<WebElement> datearguement= 
driver.findElements(By.xpath("//input[@id='sampleRetentionDate']"));

Random r = new Random();

WebElement date = datearguement.get(r.nextInt(datearguement.size()));

JavascriptExecutor js = (JavascriptExecutor) driver;

js.executeScript("arguments[0].click();", date);



	}
	public void DetailPurpose()
	{
		DetailPurpose.sendKeys("Card Body of the material");
	}
	public void CardBody()
	{
		Select select=new Select (CardBody);
		select.selectByIndex(8);
	}
	public void Module()
	{
		Select select=new Select(Module);
		select.selectByIndex(12);
	}
	public void GlueTape()
	{
		Select select=new Select(GlueTape);
		select.selectByIndex(5);
	}
	public void Inlay()
	{
		Select select=new Select(Inlay);
		select.selectByIndex(10);
	}
	public void AddTest()
	{
		AddTest.click();
	}
	public void Icon() {
	   
		Icon.click();
	
	//Clicking on Test Checkbox	
		int count = 0;

		while (count < 5) {
		    List<WebElement> checkbox = driver.findElements(By.xpath("//div[@role='option']//input[@type='checkbox']"));

		    for (WebElement checkboxes : checkbox) {

		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		        wait.until(ExpectedConditions.visibilityOf(checkbox));

		        WebElement label = checkbox.findElement(By.xpath("following-sibling::label"));
		        String labelText = label.getText().trim();

		        if (!checkbox.isSelected() && !labelText.equalsIgnoreCase("All Tests")) {

		            wait.until(ExpectedConditions.elementToBeClickable(label)).click();
		            count++;
		            
		        }
		    }
		}}}
	


	   /* WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	    
	    List<WebElement> checkboxes = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	        By.xpath("//div[@role='option']//input[@type='checkbox']")
	    ));

	    int count = 1;  // Move count outside loop

	    for (WebElement checkbox : checkboxes) {
	    	
	    	  WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(100));
	    	  wait1.until(ExpectedConditions.visibilityOf(checkbox));
	      WebElement label = checkbox.findElement(By.xpath("following-sibling::label"));
	        String labelText = label.getText().trim();

	        if (!checkbox.isSelected()  && count < 5  && !labelText.contentEquals("All Tests") ) {
	            label.click();
	            count++;
	            */// Remove break so multiple clicks can happen
	        
	        

	        	
	  
		

	
	
