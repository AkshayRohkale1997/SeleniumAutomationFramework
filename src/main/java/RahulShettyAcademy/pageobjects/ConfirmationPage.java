package RahulShettyAcademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents{

	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		
		super(driver);
		//initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".hero-primary")
	WebElement orderConfirmMsg;
	
	//Wait until confirmation message is displayed
	By confirmMsg = By.cssSelector(".hero-primary");
	
	//Action methods
	public String getConfirmationMessage() {
		
		waitForElementToAppear(confirmMsg);
		return(orderConfirmMsg.getText());
	}
}
