package PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AmazonSearch extends BasePage{
	
	public AmazonSearch (WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	WebElement search;
	
	@FindBy(xpath="//input[@id='nav-search-submit-button']")
	WebElement searchbar;
	
	@FindBy(xpath="//h2[contains(@class,'a-size-medium')]")
	List<WebElement> ProductNames;
	
	@FindBy(xpath="//a[@class='a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal']")
	WebElement SelectProduct;
	
	@FindBy(xpath="//div[@id='nav-cart-text-container']")
	WebElement Viewcart;
	
	@FindBy(xpath="//span[@class='a-truncate-cut']")
	List<WebElement> CartProducts;
	
	@FindBy(xpath="//input[@id='add-to-cart-button']")
	WebElement Add2Cart;
	
	@FindBy(xpath="(//i[@class='a-icon a-icon-checkbox'])[1]")
	WebElement CheckBox;
	
	@FindBy(xpath="//input[@name='proceedToRetailCheckout']")
	WebElement Proceed;
	
	@FindBy(xpath="//a[normalize-space()='Change']")
	WebElement ChangeAddress;
	
	@FindBy(xpath="(//i[@class='a-icon a-icon-radio'])[3]")
	WebElement SelectAddress;
	
	@FindBy(xpath="(//input[@type='submit'])[1]")
	WebElement Deliver;
	
	public void ProductSearch()
	{
		search.click();
		search.sendKeys("Wildcraft Bags");
	}
	public void searchbar()
	{
		searchbar.click();
	}
	public void CountProducts()
	{
		int totalProducts = ProductNames.size();

		System.out.println("Total Products Displayed: " + totalProducts);
	}
	public void ProductSelect()
	{
		SelectProduct.click();
	}
	public void Viewcart()
	{
		Viewcart.click();
	}
	public void Add2Cart()
	{
		String expectedProduct = "Wildcraft";

		Viewcart.click();

		boolean productExists = false;

		for(WebElement product : CartProducts)
		{
			String actualProduct = product.getText();

			if(actualProduct.contains(expectedProduct))
			{
				productExists = true;
				break;
			}
		}

		if(productExists)
		{
			System.out.println("Product already added in cart");
		}
		else
		{
			driver.navigate().back();

			Add2Cart.click();

			System.out.println("Product added successfully");
		}
	}
	public void CheckBox() // modify not to select again & again
	{
		if (!CheckBox.isSelected()) {
		    CheckBox.click();
		} 
	}
	public void Proceed()
	{
		Proceed.click();
	}
	public void ChangeAddress()
	{
		ChangeAddress.click();
	}
	public void SelectAddress()
	{
		SelectAddress.click();  // use stale element
	}
	public void Deliver()
	{
		Deliver.click();
	}
	
	
	
	
	
	
	
	
	
}
