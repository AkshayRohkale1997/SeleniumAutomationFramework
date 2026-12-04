package RahulShettyAcademy.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		
		super(driver);
		//Initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css = "div.subtotal button")
	WebElement checkout;
	
	@FindBy(css = "#toast-container")
	WebElement toastMessage;
	
	@FindBy(css = ".ng-animation")
	WebElement spinner;
	
	//Store locator to wait
	By productBy = By.cssSelector(".cartSection h3");
	
	
	//Action methods
	//Verify products displayed in cart page
	public boolean verifyProductDisplay(String productName) { 
		
		if(cartProducts.isEmpty()) {
			driver.navigate().refresh();
		}
	
		waitForElementToAppear(productBy);
		scrollWindow("100");
		
		boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText()
				.equalsIgnoreCase(productName));
		return(match); //True or false
	}
	
	//checkout
	public CheckoutPage goToCheckout() {
		
		if(toastMessage.isDisplayed()) {
			waitForWebelementToDisappear(toastMessage);
		}
		
		checkout.click();
		return new CheckoutPage(driver);
	}
}
