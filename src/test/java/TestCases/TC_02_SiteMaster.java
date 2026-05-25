package TestCases;

import org.testng.annotations.Test;
import PageObjects.SiteMaster;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_02_SiteMaster extends BaseClass{

	@Test
	public void SiteMaster() {
		SparkleLogin sl=new SparkleLogin (driver);
		sl.setUsername("G529776");
		sl.setPassword("@Rajat");
		sl.clickSubmit();
		sl.clickimage();
		
		logger.info("****TC_02_SiteMaster*****");
		
		SiteMaster sm = new SiteMaster(driver);
		
		sm.openSiteMaster();
		logger.info("Clicked on Masters");
		
		sm.EditSite("Japan");
		logger.info("Editing the filled data with New One");
		
		//sm.EnterSite("Vitre");
		//logger.info("Enter the Site Name");
		
		sm.ActiveCheckbox();
		logger.info("click on CheckBox");
		
		//sm.SaveButton();
		sm.UpdateButton();
		logger.info("Click on save/update Button");
		
		logger.info("****The Site is Saved Successfully*****");

	}

}
