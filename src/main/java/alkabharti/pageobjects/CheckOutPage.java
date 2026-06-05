package alkabharti.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import alkabharti.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	
	WebDriver driver;

	public CheckOutPage(WebDriver driver)
	{
		super(driver);
		//Initiatization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	//pageFactory
	@FindBy(css=".action__submit")
	WebElement Submit;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	@FindBy(xpath="//button[@type='button'][2]")
	WebElement SelectCountry;
	By results = By.cssSelector(".ta-results");
	

	public void selectCountry(String CountryName) {
		Actions a = new Actions(driver);
		a.sendKeys(country, CountryName).build().perform();
		waitForElementToAppear(By.cssSelector(".ta-results"));
		SelectCountry.click();
	}
	public CnfrmationPage submitOrder() {
		Submit.click();
		//CnfrmationPage cnfrmationPage = new CnfrmationPage(driver);
		return new CnfrmationPage(driver);
	}
}