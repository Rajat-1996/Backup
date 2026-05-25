package TestCases;

import org.testng.annotations.Test;
import PageObjects.ReportFormat;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_04_ReportFormat extends BaseClass {
	
	@Test
	public void ReportFormat() {
	SparkleLogin sl =new SparkleLogin(driver);
	sl.setUsername("G529776");
	sl.setPassword("@Rajat");
	sl.clickSubmit();
	sl.clickimage();
	
	logger.info("****TC_04_Report Format Started****");
	
	ReportFormat rf= new ReportFormat(driver);
	
	rf.OpenReportFormatMasters();
	logger.info("Opening ReportFormatMasters");
	
	rf.AddNewReportFormat();
	logger.info("Click to AddNewReportFormat");
	
	rf.ClicktheProductCategory();
	logger.info("Clicking the dropdown of Product");
	
	rf.selectProductCategory("ProductCategory");
	logger.info("Selecting the value from dropdown");
	
	rf.ReasonForRequest();
	logger.info("Clicking the dropdown of ReasonForRequest");
	
	rf.selectReasonforRequest("ReasonForRequest");
	logger.info("Selecting the values from dropdown");
	
	rf.TestName();
	logger.info("Clicking the TestName");
	
	rf.selectTestName("TestName");
	logger.info("Selecting the test from TestName");
	
	rf.acceptanceCriteria();
	logger.info("Entering the Values in Acceptance Criteria");
		
	rf.ChooseFile();
	logger.info("Uploading the image");
	
	rf.section1();
	logger.info("Clicking the Section1");
	
	rf.selectsection1("section1");
	logger.info("Selecting the Section1 from dropdown");
	
	rf.SequenceNo();
	logger.info("Entering the Sequence Number");
	
	rf.rowFormula();
	logger.info("Clicking the Row Checkbox");
	
	rf.Print();
	logger.info("Clicking the Print CheckBox");
	
	rf.Average();
	logger.info("Clicking the Average Button");
	
	rf.Section2Row();
	logger.info("Clicking the Section 2 Row");
	
	rf.selectSection2Row("Section2RowIDFormula");
	logger.info("Selecting the values from Dropdown");
	
	rf.Add();
	logger.info("Clicking on the Add button");
	
	rf.comma();
	logger.info("Clicking on the comma button");
	
	rf.Section2RowIDFormula();
	logger.info("Clicking the Section 2 Row");
	
	rf.selectSection2Row1("Section2RowIDFormula");
	logger.info("Selecting the values from Dropdown");
	
	rf.Add1();
	logger.info("Clicking on the Add1 button");
	
	rf.clickBraceMultipleTimes(2);
	logger.info("Clicking on the Brace button");
	
	rf.AddFormula();
	logger.info("Clicking on the AddFormula button");
	
	rf.AddSection1();
	logger.info("Clicking on the AddSection button");
	
	rf.SaveNext();
	logger.info("Clicking on the SaveNext button");
	
	}

}
