package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    WebDriver driver;   //  class-level variable

    	public BasePage(WebDriver driver) {    //  constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}
