package TestCases;

import org.testng.annotations.Test;
import PageObjects.SparkleLogin;
import PageObjects.ApproveRequest;

import TestBase.BaseClass;

public class TC_06_RequestApprove extends BaseClass {
	@Test
	public void RequestApprove() {
	SparkleLogin sl=new SparkleLogin(driver);
	sl.setUsername("G529776");
	sl.setPassword("@Rajat");
	sl.clickSubmit();
	sl.clickimage();
	
	ApproveRequest ar=new ApproveRequest(driver);
	ar.Request();
	ar.TopRequest();
	ar.Remarks();
	ar.Approved();
	//ar.Reject();
	
	
	
		
		
	}
	
}
