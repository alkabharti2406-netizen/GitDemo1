package alkabharti.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import alkabharti.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;

	public CartPage(WebDriver driver)
	{
		super(driver);
		//Initiatization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//pageFactory
	@FindBy(css=".totalRow button")
	WebElement checkOutEle;
	
	@FindBy(css=".cart h3")
	private List <WebElement> cartProducts;
	
	public Boolean VerifyProductDisplay(String ProductName)
	{
		Boolean match =	cartProducts.stream().anyMatch(s->s.getText().equalsIgnoreCase(ProductName));
		return match;
	}
	
	public CheckOutPage goTocheckOut() {
		
		checkOutEle.click();
		//CheckOutPage checkoutPage = new CheckOutPage(driver);
		return new CheckOutPage(driver);
		
	}
}