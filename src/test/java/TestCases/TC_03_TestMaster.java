package TestCases;

import org.testng.annotations.Test;
import PageObjects.TestMaster;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_03_TestMaster extends BaseClass{
	
	@Test
	public void testTestMaster() {
	SparkleLogin sl=new SparkleLogin(driver);
	sl.setUsername("G529776");
	sl.setPassword("@Rajat");
	sl.clickSubmit();
	sl.clickimage();
	
	logger.info("****TC_03_TestMaster****");
	
	TestMaster tm = new TestMaster(driver);
	
	tm.OpenTestMaster();
	logger.info("Opening the Test Master");
	
	tm.Edit();
	logger.info("Clicking on Edit Button");
	
	tm.clickProductCategoryDropdown();
	logger.info("Clicking the dropdown of Product");
	
	tm.selectProductCategory("ProductCategory");
	logger.info("Selecting the value from dropdown");
	
	tm.clickReasonForRequestDropdown();
	logger.info("Clciking the dropdown of Reason");
	
	tm.SelectReasonForRequest("ReasonForRequest");
	logger.info("Selecting the value from dropdown");
	
	tm.EnterTestName("Halogen Test");
	logger.info("Entering the Test Name");
	
	tm.EnterSampleType();
	logger.info("Entering the SampleType");
	
	tm.clickSampleTypeDropdown("SampleType");
	logger.info("Entering the SampleType");
	
	tm.EnterTestMethod("CQM_#3044# #8091345#");
	logger.info("Entering the TestMethod");
	
	tm.EnterNoofSample("10");
	logger.info("Entering the NumberOfsample");
	
	tm.clickTestEquipmentDropdown();
	logger.info("clicking the TestEquipment");
	
	tm.selectTestEquipment("TestEquipment");
	logger.info("Entering the TestEquipment");
	
	tm.isCycle();
	logger.info("Click the is cycle checkbox");
	
	tm.noOfCycle("2");
	logger.info("Entering the sample of cycle");
	
	tm.testDuration("90");
	logger.info("Entering the test duration");
	
	tm.temperatureMin("-10");
	logger.info("Entering the Min Tempearture");
	
	tm.temperatureMax("50");
	logger.info("Entering the Max Tempearture");
	
	tm.humidityMin("25");
	logger.info("Entering the Min Humidity");
	
	tm.humidityMax("50");
	logger.info("Entering the Max Humidity");
	
	tm.price("2345");
	logger.info("Entering the Test Price");
	
	tm.Box();
	logger.info("Selecting the Box Radio Button");
	
	tm.active();
	logger.info("Clicking the active Checkbox");
	
	tm.submit();
	logger.info("Clicking the Submit Button");
	
	}
	
}
