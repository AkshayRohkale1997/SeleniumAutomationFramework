package RahulShettyAcademy.AbstractComponents;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.OrdersPage;

public class AbstractComponents { //holding all reusable code - it will be parent of all classes

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor jse;
	
	
	public AbstractComponents(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement ordersHeader;
	
	@FindBy(css = "#toast-container")
	WebElement toastMessage;
	
	@FindBy(css = ".ng-animation")
	WebElement spinner;
	
	
	//Wait until element is visible
	public void waitForElementToAppear(By findBy) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	//Wait until element is clickable
	public void waitForWebelementToClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	//Wait until webelement is visible
	public void waitForWebelementToAppear(WebElement element) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	//Wait until element is invisible
	public void waitForWebelementToDisappear(WebElement element) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	//Scroll the window
	public void scrollWindow(String value) {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,"+value+")"); //Console - write a script - Place script here
	}
	
		
	//Cart
	public CartPage goToCartPage() {
		
		waitForWebelementToDisappear(spinner);
		cartHeader.click();
		return new CartPage(driver);
	}
	
	//Orders
	public OrdersPage goToOrdersPage() {
		
		waitForWebelementToDisappear(spinner);
		ordersHeader.click();
		return new OrdersPage(driver);
	}

}
