package alkabharti.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import alkabharti.TestComponent.BaseTest;
import alkabharti.pageobjects.CartPage;
import alkabharti.pageobjects.CheckOutPage;
import alkabharti.pageobjects.CnfrmationPage;
import alkabharti.pageobjects.LandingPage;
import alkabharti.pageobjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {
	public LandingPage landingPage;
	public ProductCatalogue praductcatalogue;
	public CnfrmationPage cnfrmationPage ;
 @Given("I landed on Eccomerce page")
 public void I_landed_on_Eccomerce_page() throws IOException
  {
	landingPage = launchApplication();
 }
 
 @Given("^Loggedin with username(.+) and password(.+)$")
 public void loggedin_with_username_and_password(String username,String password)
 {
	  praductcatalogue=landingpage.loginApplication(username , password);
 }
 @When("^ I add product (.+) to cart$")
 public void I_add_product_to_cart(String productName)
 {
	 List<WebElement> products= praductcatalogue.getProductList();
		praductcatalogue.addProductToCart(productName);
		CartPage cartpage=praductcatalogue.goToCartPage();
 }
 @When("^checkout(.+) and submit the order$")
 public void checkout_and_submit_the_order(String productName)
 {
	 CartPage cartpage=praductcatalogue.goToCartPage();
		
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkoutPage =cartpage.goTocheckOut();
		checkoutPage.selectCountry("India");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,2000)");
		 cnfrmationPage= checkoutPage.submitOrder();
		
 }
 @Then("{string} message is displayed on Confirmationpage")
 public void message_displayed_confirationPage(String string)
 {
	 String cnfrmMsg =cnfrmationPage.getCnfrmationMessage();
		Assert.assertTrue(cnfrmMsg.equalsIgnoreCase(string));
 }
}
