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
	
	
	//Wait for the element to appear
	public void waitForElementToAppear(By findBy) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	//Wait for webelement to appear
	public void waitForWebelementToAppear(WebElement ele) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	//Wait for the element to disappear
	public void waitForWebelementToDisappear(WebElement ele) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
	//Scroll the window
	public void scrollWindow(String value) {
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,"+value+")"); //Console - write a script - Place script here
	}
	
	//Cart
	public CartPage goToCartPage() {
		
		waitForWebelementToDisappear(toastMessage);
		waitForWebelementToDisappear(spinner);
		cartHeader.click();
		return new CartPage(driver);
	}
	
	//Orders
	public OrdersPage goToOrdersPage() {
		
		waitForWebelementToDisappear(toastMessage);
		waitForWebelementToDisappear(spinner);
		ordersHeader.click();
		return new OrdersPage(driver);
	}

}
