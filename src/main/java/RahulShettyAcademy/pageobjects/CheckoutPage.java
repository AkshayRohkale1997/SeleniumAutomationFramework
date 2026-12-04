package RahulShettyAcademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{

	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[text()='Credit Card Number ']/following-sibling::input")
	private WebElement creditCardNumber;
	
	@FindBy(xpath = "//div[text()='CVV Code ']/following-sibling::input")
	private WebElement cvvCode;
	
	@FindBy(xpath = "//div[text()='Name on Card ']/following-sibling::input")
	private WebElement cardHolderName;
	
	@FindBy(xpath = "//div[text()='Apply Coupon ']/following-sibling::input")
	private WebElement cuponBox;
	
	@FindBy(css = "[type='submit']")
	private WebElement submitCupon;
	
	@FindBy(xpath = "//p[text()='* Invalid Coupon']")
	private WebElement invalidCupon;
	
	@FindBy(css = "input[placeholder='Select Country']")
	private WebElement enterCountry;
	
	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	private WebElement selectCountry;
	
	@FindBy(css = ".action__submit")
	WebElement placeOrder;
	
	@FindBy(css = "#toast-container")
	private WebElement toastMessage;
	
	@FindBy(css = ".ng-animation")
	private WebElement spinner;
	
	//wait for Visibilty of element
	By visibleElement = By.xpath("//div[text()='Credit Card Number ']/following-sibling::input");
	
	//wait for visibility of country results
	By countryList = By.cssSelector(".ta-results");
	
	//Action methods
	//Enter payment details
	public void enterPaymentDetails(String cardNumber, String cvv, String name) {
		
		waitForElementToAppear(visibleElement);
		scrollWindow("150");
		
		creditCardNumber.clear();
		creditCardNumber.sendKeys(cardNumber);
		cvvCode.sendKeys(cvv);
		cardHolderName.sendKeys(name);
	}
	
	//Select country
	public void selectCountry(String countryName) {
		
		Actions act = new Actions(driver);
		
		act.sendKeys(enterCountry, countryName).build().perform();
		waitForElementToAppear(countryList);
		selectCountry.click();
	}
	
	//Submit the order
	public ConfirmationPage placeOrder() {
		
		placeOrder.click();
		return new ConfirmationPage(driver);
	}
	
	//Verify invalid cupon error message
	public boolean invalidCuponValidation(String cuponCode) {
		waitForElementToAppear(visibleElement);
		scrollWindow("150");
		
		cuponBox.sendKeys(cuponCode);
		submitCupon.click();
		waitForWebelementToAppear(invalidCupon);
		waitForWebelementToDisappear(spinner);
		return(invalidCupon.isDisplayed());
	}
	
	
	
}
