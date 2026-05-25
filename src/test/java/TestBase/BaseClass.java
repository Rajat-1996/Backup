package TestBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {

    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeTest
    @Parameters({ "os", "browser" })
    public void setup(
            @Optional("windows") String os,
            @Optional("chrome") String br) throws IOException {

        // Logger
        logger = LogManager.getLogger(this.getClass());
        logger.info("Running tests on OS: " + os);
        logger.info("Running tests on Browser: " + br);

        // Load config.properties
        FileReader file = new FileReader(".//src//test//resources//config.properties");
        p = new Properties();
        p.load(file);

        // Browser selection
        switch (br.toLowerCase()) {
        
        	case "chrome":
            driver = new ChromeDriver();
            break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                logger.error("Invalid browser name: " + br);
                throw new RuntimeException("Browser not supported");
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(p.getProperty("appURL"));
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) 
        {
           // driver.quit();
        }
    }

    // Utility methods
    public String randomString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(3) + "@" +
               RandomStringUtils.randomNumeric(3);
    }
}
