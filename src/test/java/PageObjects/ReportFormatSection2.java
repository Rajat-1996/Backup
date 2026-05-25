package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReportFormatSection2 extends BasePage{

	public ReportFormatSection2(WebDriver driver) 
	{
		super (driver);

	}
	@FindBy(xpath="//a[@title='Masters']")
	WebElement Masters;
	
	@FindBy(xpath="//a[text()='Report Format Master']")
	WebElement ReportFormatMaster;
	
	@FindBy(xpath="//input[@placeholder='Search…']")
	WebElement Search;
	
	@FindBy(xpath="//button[@class='btn btn-outline-success btnSearchPart']")
	WebElement SearchIcon;
	
	@FindBy(xpath="//a[@title='Edit Report Format']")
	WebElement Edit;
	
	@FindBy(xpath="//button[text()='Next ']")
	WebElement Next;
	
	@FindBy(xpath="//select[@id='section2Id']")
	WebElement Section2Name;
	
	@FindBy(xpath="//button[text()='Save']")
	WebElement Save;
	
	@FindBy(xpath="//button[contains(text(),'Next')]")
	WebElement NextButton;
	
	@FindBy(xpath="//select[@id='section2RowId']")
	WebElement Section2RowName;
	
	@FindBy(xpath="//input[@name='iSequenceNo']")
	WebElement SeqNo;
	
	@FindBy(xpath="//button[text()='Save']")
	WebElement SaveButton;
	
	@FindBy(xpath="//button[text()='Next ']")
	WebElement Nexts;
	
	@FindBy(xpath="//select[@id='reportFormatSection2RowId']")
	WebElement Section2Row;
	
	@FindBy(xpath="//select[@id='reportFormatSection1Id']")
	WebElement Section1;
	
	@FindBy(xpath="//input[@id='isManualValue']")
	WebElement ManualValue;
	
	@FindBy(xpath="//button[normalize-space()='Save']")
	WebElement SaveButon;
	
	@FindBy(xpath="//button[text()='Next ']")
	WebElement Naxt;
	
	@FindBy(xpath="//input[@name='no_Of_Chart']")
	WebElement Noofchart;
	
	@FindBy(xpath="//select[@name='chart_No']")
	WebElement Chart;
	
	@FindBy(xpath="//input[@name='title']")
	WebElement title;
	
	@FindBy(xpath="//input[@name='x_AxisName']")
	WebElement x_AxisName;
	
	@FindBy(xpath="//input[@name='y_AxisName']")
	WebElement y_AxisName;
	
	@FindBy(xpath="//select[@id='reportFormat_Section_1_Id']")
	WebElement selectsection1;
	
	//@FindBy(xpath="//select[@id='reportFormat_Section_2_Row_Id']")
	//WebElement Section2Rowselect;
	
	@FindBy(xpath="//button[normalize-space()='Add']")
	WebElement Add;
	
	@FindBy(xpath="//button[normalize-space()=' Save']")
	WebElement Saving;
	
	public void OpenReportFormatMasters()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		//Click the master menu
		wait.until(ExpectedConditions.elementToBeClickable(Masters)).click();
		
		//click the ReportFormatMatser Element
		wait.until(ExpectedConditions.elementToBeClickable(ReportFormatMaster)).click();
	}
	public void SearchTestName()
	{
		Search.click();
		Search.sendKeys("Antenna Design and Module Location");
	}
	public void Searchbar()
	{
		SearchIcon.click();
	}
	public void EditIcon()
	{
		Edit.click();
	}
	public void NextButton()
	{
		Next.click();
	}
	public void Section2Name()
	{
		Select select =new Select(Section2Name);
		select.selectByVisibleText("Calculation Yes");
	}
	public void SaveButton() 
	{
		Save.click();
		driver.switchTo().alert().accept();//for clicking OK to msg Box
	}
	public void Next()
	{
		NextButton.click();
	}
	public void Section2RowName()
	{
		Select select =new Select(Section2RowName);
		select.selectByVisibleText("Average");
	}
	public void SeqNo() 
	{
		SeqNo.sendKeys("1");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void Save() 
	{
		SaveButton.click();
		driver.switchTo().alert().accept();//for clicking OK to msg Box
	}
	public void Nexts()
	{
		Nexts.click();
	}
	public void Section2Row()
	{
		Select select=new Select(Section2Row);
		select.selectByVisibleText("Average");
	}
	public void Section1()
	{
		Select select=new Select(Section1);
		select.selectByVisibleText("Card Warpage");
	}
	public void ManualValue()
	{
		ManualValue.click();
	}
	public void SaveButon()
	{
		SaveButon.click();
		driver.switchTo().alert().accept();
	}
	public void Naxt()
	{
		Naxt.click();
	}
	public void Noofchart()
	{
		Noofchart.click();
		Noofchart.sendKeys("1");
	}
	public void chart()
	{
		Select select=new Select(Chart);
		select.selectByVisibleText("1");
	}
	public void title()
	{
		title.sendKeys("Card Thickness");
	}
	public void x_AxisName()
	{
		x_AxisName.sendKeys("No. of NPI Sample");
	}
	public void y_AxisName()
	{
		y_AxisName.sendKeys("Dimension of Cards");
	}
	public void selectsection1()
	{
		Select select=new Select(selectsection1);
		select.selectByVisibleText("Card Warpage");
	}
	/*public void Section2Rowselect()
	{
		Select select=new Select(Section2Rowselect);
		select.selectByVisibleText("Average");
	}*/
	public void Add()
	{
		Add.click();
	}
	public void Saving()
	{
		Saving.click();
		driver.switchTo().alert().accept();
	}

}
