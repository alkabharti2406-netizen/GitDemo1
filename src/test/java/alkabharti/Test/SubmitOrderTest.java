package alkabharti.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import alkabharti.TestComponent.BaseTest;
import alkabharti.pageobjects.CartPage;
import alkabharti.pageobjects.CheckOutPage;
import alkabharti.pageobjects.CnfrmationPage;
import alkabharti.pageobjects.LandingPage;
import alkabharti.pageobjects.OrdersPage;
import alkabharti.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {
	String ProductName="ZARA COAT 3";

	
		@Test(dataProvider="getData", groups= {"Purchase"})//,retryAnalyzer= Retry.class)
		public void submitOrder(HashMap<String ,String> input) throws IOException
		{
		
		//LandingPage landingpage =launchApplication();
	
	ProductCatalogue praductcatalogue=landingpage.loginApplication(input.get("email"), input.get("password"));
	
	List<WebElement> products= praductcatalogue.getProductList();
	praductcatalogue.addProductToCart(input.get("ProductName"));
	CartPage cartpage=praductcatalogue.goToCartPage();
	
	Boolean match = cartpage.VerifyProductDisplay(input.get("ProductName"));
	Assert.assertTrue(match);
	CheckOutPage checkoutPage =cartpage.goTocheckOut();
	checkoutPage.selectCountry("India");
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,2000)");
	CnfrmationPage cnfrmationPage= checkoutPage.submitOrder();
	String cnfrmMsg =cnfrmationPage.getCnfrmationMessage();
	Assert.assertTrue(cnfrmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//driver.close(); 
}
		
		@Test(dependsOnMethods= {"submitOrder"})
		public void OrderHistoryTset()
		{
			//ZARA COAT 3
			ProductCatalogue praductcatalogue=landingpage.loginApplication("alkabharti2406@gmail.com", "Ankush@123");
			OrdersPage orderpage = praductcatalogue.goToOrdersPage();
			Assert.assertTrue(orderpage.VerifyOrderDisplay(ProductName));
		}
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
			//HashMap<String ,String> map = new HashMap<String ,String>();
			//map.put("email", "alkabharti2406@gmail.com");
			//map.put("password", "Ankush@123");
			//map.put("ProductName", "ZARA COAT 3");
			
			//HashMap<String ,String> map1 = new HashMap<String ,String>();
			//map1.put("email", "anshika@gmail.com");
			//map1.put("password", "Iamking@000");
			//map1.put("ProductName", "ADIDAS ORIGINAL");
			List<HashMap<String , String>>data=getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\alkabharti\\data\\PurchaseOrder.json");
			return new Object[][] { {data.get(0)},{data.get(1)}};
		}

}
