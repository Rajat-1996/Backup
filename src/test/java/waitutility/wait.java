package waitutility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
import java.time.Duration;
 
public class wait {
    private WebDriver driver;
    WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(10));
    public wait(WebDriver driver) {
        this.driver = driver;
    }
    // Method for explicit wait
    public void waitForElementToBeVisible(WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
 
    public void waitForElementToBeClickable(WebElement element, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
 
	public static boolean until(ExpectedCondition<WebElement> visibilityOf) {
		// TODO Auto-generated method stub
		return false;
	}
 
    // Add more wait methods as needed
}
 