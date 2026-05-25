package TestCases;

import org.testng.annotations.Test;

import TestBase.BaseClass;

public class Amazon_login extends BaseClass {

	@Test
	public void Amazon_login() throws InterruptedException {
		
	logger.info("***Starting Amazon Login***");
		
	PageObjects.Amazon_login Al=new PageObjects.Amazon_login(driver);
	
	Al.clickHover();
	Al.EnterMobile();
	Al.Submit();
	Al.password();
	Al.SignInSubmit();
	
	Thread.sleep(5000);
	driver.close();

		
		
	}
	

}
