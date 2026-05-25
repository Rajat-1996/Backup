package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_002_LoginTest extends BaseClass
{
	@Test
	public void verify_login()
    
	{
		logger.info("***Starting TC_002_LoginTest ***");
		logger.debug("Capturing applications debug log");
		
		try
		{
		//Home Page
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account link on the HomePage");
		hp.clickLogin();
		logger.info("Clicked on Login link under My Account");
		
		
		//Login Page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("Email"));
		lp.setPassword(p.getProperty("Password"));
		lp.clickLogin(); //Login Button
		logger.info("Clicked on Login Button");
		
		//My Account Page
				SparkleLogin macc=new SparkleLogin(driver);
						
				boolean targetPage=macc.isMyAccountPageExists();
				
				if (targetPage==true)
				{
				logger.info("Login Test Passed");
				Assert.assertTrue(true);
				}
				else
				{
				 logger.error("Login Test Failed");
				 Assert.fail();
				}
	}
				catch(Exception e)
				{
					Assert.fail();
				}
				
				logger.info("****Finished TC_002_LoginTest****");
			}
		}
		
		
