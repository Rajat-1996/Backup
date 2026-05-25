package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import TestBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass{
	
	@Test
	public void verify_account_registration()
	{
		logger.info("**** Starting TC_001_AccountRegistrationTest  *****");
		
		logger.debug("Application logs started......");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount link");
		
		hp.clickRegister();
		logger.info("Clicked on registration link");
		
		
		logger.info("Entering customer details.. ");
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
		regpage.setTelephone(randomeNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("clicked on continue..");
		
		String confmsg=regpage.getConfirmationMsg();
		
		logger.info("Validating expected message..");
		
		Assert.assertEquals(confmsg, "Your Account Has Been Created!","Account creation failed");		
				
		}
		catch(Exception e)
		{
			logger.error("Test Failed..");
			logger.debug("debug logs....");
			Assert.fail();
		}
		
		logger.debug("Application logs end.......");
		logger.info("**** Finished TC_001_AccountRegistrationTest  *****");
		
	}
	
	
	
	
}








