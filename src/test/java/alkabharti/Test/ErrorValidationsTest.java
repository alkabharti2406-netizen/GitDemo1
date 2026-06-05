package alkabharti.Test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import alkabharti.TestComponent.BaseTest;
import alkabharti.pageobjects.CartPage;
import alkabharti.pageobjects.CheckOutPage;
import alkabharti.pageobjects.CnfrmationPage;
import alkabharti.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {

	
		@Test(groups= {"ErrorHandling"})
		public void LoginErrorValidation() throws IOException
		{
		String ProductName="ZARA COAT 3";
		//LandingPage landingpage =launchApplication();
	
	ProductCatalogue praductcatalogue=landingpage.loginApplication("alkabharti2406@gmail.com", "Ankush@23");
	
	landingpage.getErrorMessage();
	Assert.assertEquals("Incorrect email or password.",landingpage.getErrorMessage() );

	
	
	}


		@Test
		public void ProductErrorValidation() throws IOException
		{
		String ProductName="ZARA COAT 3";
		//LandingPage landingpage =launchApplication();
	
	ProductCatalogue praductcatalogue=landingpage.loginApplication("anshika@gmail.com", "Iamking@000");
	
	List<WebElement> products= praductcatalogue.getProductList();
	praductcatalogue.addProductToCart(ProductName);
	CartPage cartpage=praductcatalogue.goToCartPage();
	
	Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 33");
	Assert.assertFalse(match);
	
}
		}
