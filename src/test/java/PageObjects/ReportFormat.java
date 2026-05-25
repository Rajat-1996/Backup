package PageObjects;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReportFormat extends BasePage{
	
	public ReportFormat (WebDriver driver)
	{
		super (driver);
	}

	@FindBy(xpath="//a[@title='Masters']")
	WebElement Masters;
	
	@FindBy(xpath="//a[text()='Report Format Master']")
	WebElement ReportFormatMaster;
	
	@FindBy(xpath="//button[text()=' ADD New Report Format']")
	WebElement AddNewReportFormat;
	
	@FindBy(xpath="//select[@id='productCategoryId']")
	WebElement ProductCategory;
	
	@FindBy(xpath="//select[@id='reasonForRequestId']")
	WebElement ReasonForRequest;
	
	@FindBy(xpath="//select[@id='testId']")
	WebElement TestName;
	
	@FindBy(xpath="//input[@id='acceptanceCriteria']")
	WebElement acceptanceCriteria;
	
	@FindBy(xpath="//input[@id='imageName']")
	WebElement ChooseFile;
	
	@FindBy(xpath="//select[@id='section_1_ID']")
	WebElement section_1_ID;
	
	@FindBy(xpath="//input[@name='iSequenceNo']")
	WebElement iSequenceNo;
	
	@FindBy(xpath="//input[@id='rowFormula']")
	WebElement rowFormula;
	
	@FindBy(id="isPrint")
	WebElement Print;
	
	@FindBy(xpath="//select[@id='Section1IDFormula']")
	WebElement Section1IDFormula;
	
	@FindBy(xpath="//select[@id='Section2RowIDFormula']")
	WebElement Section2RowIDFormula;
	
	@FindBy(xpath="//button[text()='Average']")
	WebElement Average;
	
	@FindBy(xpath="(//button[i[contains(@class,'fa-plus')] and contains(@class,'formulaButton')])[2]")
	WebElement Add;
	
	@FindBy(xpath="//button[text()=',']")
	WebElement Comma;
	
	@FindBy(xpath="//button[text()=')']")
	WebElement Brace;
	
	@FindBy(xpath="(//button[i[contains(@class,'fa-plus')] and contains(@class,'formulaButton')])[4]")
	WebElement AddFormula;
	
	@FindBy(xpath="(//button[i[contains(@class,'fa-plus')] and contains(@class,'formulaButton')])[5]")
	WebElement AddSection1;
	
	@FindBy(xpath="//button[@type='submit' and contains(.,'Save & Next')]")
	WebElement SaveNext;
	
	public void OpenReportFormatMasters()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		//Click the master menu
		wait.until(ExpectedConditions.elementToBeClickable(Masters)).click();
		
		//click the ReportFormatMatser Element
		wait.until(ExpectedConditions.elementToBeClickable(ReportFormatMaster)).click();
	}
	public void AddNewReportFormat()
	{
		AddNewReportFormat.click();
	}
	public void ClicktheProductCategory()
	{
		ProductCategory.click();
	}
	public void selectProductCategory(String option)
	{
		Select select = new Select(ProductCategory);
		select.selectByVisibleText("Banking Card");
	}
	public void ReasonForRequest()
	{
		ReasonForRequest.click();
	}
	public void selectReasonforRequest(String option)
	{
		Select select = new Select(ReasonForRequest);
		select.selectByVisibleText("Contactless Card (PICC) - Inlays / Antenna");
	}
	public void TestName()
	{
		this.TestName.click();
	}
	public void  selectTestName(String option)
	{
		Select select=new Select (TestName);
		select.selectByVisibleText("Antenna Design and Module Location");
	}
	public void acceptanceCriteria()
	{
		this.acceptanceCriteria.click();
		this.acceptanceCriteria.sendKeys("ISO 7810 , ISO 10373-1");
	}
	public void ChooseFile()
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.id("imageName")));
	    String filepath ="C:\\Users\\g529776\\OneDrive - myidemia\\Bureau\\NPI\\CardDimension.jpg";
	    ChooseFile.sendKeys(filepath);
	}
	public void section1()
	{
		this.section_1_ID.click();
	}
	public void  selectsection1(String option)
	{
		Select select =new Select(section_1_ID);
		select.selectByIndex(1);
	}
	public void SequenceNo()
	{
		this.iSequenceNo.click();
		this.iSequenceNo.sendKeys("1");
	}
	public void Print()
	{
		if(!Print.isSelected())
			{
				Print.click();
			}
	}
	public void rowFormula()
	{
		this.rowFormula.click();
	}
	public void Average()
	{
		this.Average.click();
	}
	public void Section2Row()
	{
		this.Section2RowIDFormula.click();
	}
	public void selectSection2Row(String option)
	{
		Select select =new Select(Section2RowIDFormula);
		select.selectByIndex(2);
	}
	public void Add()
	{
		this.Add.click();
	}
	public void comma()
	{
		this.Comma.click();
	}
	public void Section2RowIDFormula()
	{
		this.Section2RowIDFormula.click();
	}
	public void selectSection2Row1(String option)
	{
		Select select =new Select(Section2RowIDFormula);
		select.selectByIndex(1);
	}
	public void Add1()
	{
		this.Add.click();
	}
	public void clickBraceMultipleTimes(int count)
	{
	    for(int i = 0 ; i < count ; i++)
	    {
	        this.Brace.click();
	    }
	}
	public void AddFormula()
	{
		this.AddFormula.click();
	}
	public void AddSection1()
	{
		this.AddSection1.click();
	}
	public void SaveNext()
	{
		this.SaveNext.click();
	}
	
	
}
