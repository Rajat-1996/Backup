package TestCases;

import org.testng.annotations.Test;
import PageObjects.RequestCreation;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_07_RequestCreation extends BaseClass{
	@Test
	public void RequestCreation()
	{
		SparkleLogin sl=new  SparkleLogin(driver);
		sl.setUsername("G526521");
		sl.setPassword("123456");
		sl.clickSubmit();
		sl.clickimage();
		
		RequestCreation rc=new RequestCreation(driver);
		rc.Request();
		rc.Site();
		rc.ProductCategory();
		rc.SelectReasonForRequest("ReasonForRequest");
		rc.Sample();
		//rc.sampleRetention();
		rc.DetailPurpose();
		rc.CardBody();
		rc.Module();
		rc.GlueTape();
		rc.Inlay();
		rc.AddTest();
		rc.Icon();
		//rc.Checkbox();
		
		
		
		
		
		
		
	}
	
	
	
	
	
	

}
