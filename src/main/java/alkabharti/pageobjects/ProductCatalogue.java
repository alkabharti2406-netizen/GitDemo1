package alkabharti.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import alkabharti.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;

	public ProductCatalogue(WebDriver driver)
	{
		//Initiatization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement>products=driver.findElements(By.cssSelector(".mb-3"));
	//pageFactory
	@FindBy(css=".mb-3")
	List<WebElement> products;
	By productBy=By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage =By.id("toast-container");
	By spinner =By.cssSelector(".ng-animating");
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productBy);
		//CartPage cartpage = new CartPage(driver);
	return products;
}

	public WebElement getProductByName(String ProductName) {
		WebElement prod = products.stream().filter(s->s.findElement(By.cssSelector("b")).getText().
				equals(ProductName)).findFirst().orElse(null);
		return prod;
	}
	public void addProductToCart(String ProductName)
	{
		WebElement prod = getProductByName(ProductName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
	}
}