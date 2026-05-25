package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.SparkleLogin;
import TestBase.BaseClass;

public class TC_01_SparkleLogin extends BaseClass {

    @Test
    public void Sparkle_Login() {

        logger.info("***** Starting TC_004_SparkleLogin *****");

        SparkleLogin sl = new SparkleLogin(driver);

        sl.setUsername(p.getProperty("Username"));
        logger.info("Entered Username");

        sl.setPassword(p.getProperty("password"));
        logger.info("Entered Password");

        sl.clickSubmit();
        logger.info("Clicked on Login button");

        sl.clickimage();
        logger.info("Clicked on NPI Image");

        logger.info("***** Finished TC_004_SparkleLogin *****");
    }
}
