package TestCases;

import org.testng.annotations.Test;

import PageObjects.ReportFormatSection2;
import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_05_RePortFormatSection2 extends BaseClass {
	
	@Test
	public void ReportFormatSection2() {
	SparkleLogin sl= new SparkleLogin(driver);
	sl.setUsername("G529776");
	sl.setPassword("@Rajat");
	sl.clickSubmit();
	sl.clickimage();
		
	logger.info("Launching the ReportFormatSection2");
	ReportFormatSection2 rfs=new ReportFormatSection2(driver);
	
	logger.info("Open ReportFormatSection");
	rfs.OpenReportFormatMasters();
	
	rfs.SearchTestName();
	
	rfs.Searchbar();
	
	rfs.EditIcon();
	
	rfs.NextButton();
	
	rfs.Section2Name();
	
	rfs.SaveButton();
	
	rfs.Next();
	
	rfs.Section2RowName();
	
	rfs.SeqNo();
	
	//rfs.SaveButton();
			
	rfs.Nexts();
	
	rfs.Section2Row();
	
	rfs.Section1();
	
	rfs.ManualValue();
	
	//rfs.SaveButon();
	
	rfs.Naxt();
	
	rfs.Noofchart();
	
	rfs.chart();
	
	rfs.title();
	
	rfs.x_AxisName();
	
	rfs.y_AxisName();
	
	rfs.selectsection1();
	
	//rfs.Section2Rowselect(); only one value is used for chart
	
	//rfs.Add();
	
	//rfs.Saving();
	}
	
}
