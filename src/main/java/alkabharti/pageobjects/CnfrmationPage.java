package alkabharti.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import alkabharti.AbstractComponent.AbstractComponent;

public class CnfrmationPage extends AbstractComponent {
	
	WebDriver driver;

	public CnfrmationPage(WebDriver driver)
	{
		super(driver);
		//Initiatization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".hero-primary")
	WebElement cnfrmationMessage;
	
	public String getCnfrmationMessage() {
		return cnfrmationMessage.getText();
	}
	

}
