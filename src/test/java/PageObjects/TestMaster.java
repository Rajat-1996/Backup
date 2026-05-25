package PageObjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import waitutility.wait;

public class TestMaster extends BasePage{
	
	public TestMaster (WebDriver driver)
	{
		super (driver);
	}
	
	@FindBy(xpath="//a[@title='Masters']")
	WebElement Masters;
	
	@FindBy(xpath="//a[normalize-space()='Test Master']")
	WebElement TestMasterLink;
	
	@FindBy(xpath="//a[@title='Edit']")
	WebElement Edit;
	
	@FindBy(xpath="//select[@id='productCategoryId']")
	WebElement ProductCategory;
	
	@FindBy(xpath="//select[@id='reasonForRequestId']")
	WebElement ReasonForRequest;
	
	@FindBy(xpath="//input[@placeholder='Enter Test Name']")
	WebElement TestName;
	
	@FindBy(xpath="//select[@id='sampleTypeId']")
	WebElement SampleType;
	
	@FindBy(xpath="//input[@name='testMethod']")
	WebElement TestMethod;
	
	@FindBy(xpath="//input[@name='numberOfSample']")
	WebElement NumberOfSample;
	
	@FindBy(xpath="//select[@id='testEquipmentId']")
	WebElement TestEquipment;
	
	@FindBy(xpath="//input[@id='isCycle']")
	WebElement iscycle;
	
	@FindBy(xpath="//input[@name='noOfCycle']")
	WebElement noOfCycle;
	
	@FindBy(xpath="//input[@name='testDuration']")
	WebElement testDuration;
	
	@FindBy(xpath="//input[@name='temperatureMin']")
	WebElement temperatureMin;
	
	@FindBy(xpath="//input[@name='temperatureMax']")
	WebElement temperatureMax;
	
	@FindBy(xpath="//input[@name='humidityMin']")
	WebElement humidityMin;
	
	@FindBy(xpath="//input[@name='humidityMax']")
	WebElement humidityMax;
	
	@FindBy(xpath="//input[@name='price']")
	WebElement price;
	
	@FindBy(xpath="//input[@value='Box']")
	WebElement Box;
	
	@FindBy(xpath="//input[@id='active']")
	WebElement active;
	
	//@FindBy(xpath="//button[@type='submit']")// Saving for new data
	@FindBy(xpath="//button[text()='Update']") // For Update
	WebElement submit;
	
	public void OpenTestMaster()
	 {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
          
        // Click Masters menu once
        wait.until(ExpectedConditions.elementToBeClickable(Masters)).click();

        // Click Test Master after menu opens
        wait.until(ExpectedConditions.elementToBeClickable(TestMasterLink)).click();
	 }
	public void Edit()
	{
		Edit.click();
	}
	public void clickProductCategoryDropdown()
	{
		ProductCategory.click();
	}
	public void selectProductCategory(String option)
	{
		Select select = new Select(ProductCategory);
		select.selectByVisibleText("Banking Card");
	}
	public void clickReasonForRequestDropdown()
	{
		ReasonForRequest.click();
	}
	public void SelectReasonForRequest(String Option)
	{
		Select select =new Select(ReasonForRequest);
		select.selectByVisibleText("Dual Card (DICC) - Inlays / Antenna");
	}
	public void EnterTestName(String TestNameText) 
	{
		//this.TestName.clear(); if this not work then use Ctrl+All+Delete
		this.TestName.click();
		this.TestName.sendKeys(Keys.CONTROL + "a");
	    this.TestName.sendKeys(Keys.DELETE);
	    this.TestName.sendKeys(TestNameText);
	}
	public void EnterSampleType()
	{
		SampleType.click();
	}
	public void clickSampleTypeDropdown(String Option)
	{
		Select select =new Select(SampleType);
		select.selectByVisibleText("Card Body with Scratch Label");
	}
	public void EnterTestMethod(String TestMethod)
	{
		this.TestMethod.clear();
		this.TestMethod.sendKeys(TestMethod);
	}
	public void EnterNoofSample(String NumberOfsample)
	{
		this.NumberOfSample.clear();
		this.NumberOfSample.sendKeys(NumberOfsample);
	}
	public void clickTestEquipmentDropdown()
	{
		TestEquipment.click();
	}
	public void selectTestEquipment(String option)
	{
		Select select =new Select(TestEquipment);
		select.selectByVisibleText("Dial Gauge");
	}
	public void isCycle()
	{
		 if (!iscycle.isSelected()) {
			 iscycle.click(); }
	}
	public void noOfCycle(String noOfCycle)
	{
		this.noOfCycle.clear();
		this.noOfCycle.sendKeys(noOfCycle);
	}
	public void testDuration(String testDuration)
	{
		this.testDuration.clear();
		this.testDuration.sendKeys(testDuration);
	}
	public void temperatureMin(String temperatureMin)
	{
		this.temperatureMin.clear();
		this.temperatureMin.sendKeys(temperatureMin);
	}
	public void temperatureMax(String temperatureMax)
	{
		this.temperatureMax.clear();
		this.temperatureMax.sendKeys(temperatureMax);
	}
	public void humidityMin(String humidityMin)
	{
		this.humidityMin.clear();
		this.humidityMin.sendKeys(humidityMin);
	}
	public void humidityMax(String humidityMax)
	{
		this.humidityMax.clear();
		this.humidityMax.sendKeys(humidityMax);
	}
	public void price(String price)
	{
		this.price.clear();
		this.price.sendKeys(price);
	}
	public void Box()
	{
		this.Box.click();
	}
	public void active()
	{
	    if (!active.isSelected()) {
	        active.click(); }
	}
	public void submit()
	{
		submit.click();
	}
	
}
