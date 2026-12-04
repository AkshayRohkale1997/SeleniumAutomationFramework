package RahulShettyAcademy.Tests;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {
	
	public static void main(String[] args) throws Exception {
		
		String productName = "ZARA COAT 3";
		String countryName = "India";
		
		//Here chromedriver will be automatically downloaded in your system based on your chrome browser version
		//Replaced system.setproperties file
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		JavascriptExecutor jse = (JavascriptExecutor)driver; //driver will go and execute javascript	
		Actions actions = new Actions(driver);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		//Login
		driver.findElement(By.id("userEmail")).sendKeys("akshay55@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Akshay@12345");
		driver.findElement(By.id("login")).click();
		
		
		//1st page - Product List page
		//Scroll the window
		Thread.sleep(2000L);
		jse.executeScript("window.scrollBy(0,100)"); //Console - write a script - Place script here
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.mb-3")));
		
		//Grab all the products into a list - with a generic locator - common locator applicable to all products
		List<WebElement> productList = driver.findElements(By.cssSelector("div.mb-3"));
		
		//driver.findElement - scans entire page
 		WebElement prod = productList.stream().filter(product -> product.findElement(By.cssSelector("b")).getText()
 		.equals(productName)).findFirst().orElse(null);
 		
 		//prod.findElement - Search scope is limited to inside iterated product only - it scans only that product body
		prod.findElement(By.cssSelector("div.card-body button:last-of-type")).click();
		
		//Toast message disappear after 5 sec - product added to cart
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		//Animation - page loading after click on add to cart - ask to developer for its locator
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animation")));
		
		//Click on Cart
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		
		//2nd page - Cart page
		//Scroll the window
		Thread.sleep(2000L);
		jse.executeScript("window.scrollBy(0,100)");
		
		//Verify products added into cart - generic locator - get a list of products
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		
		//Checkout
		driver.findElement(By.cssSelector("div.subtotal button")).click();
		
		
		//3rd page - payment/shipping details page	
		//scroll the window - payment details page
		Thread.sleep(2000L);
		jse.executeScript("window.scrollBy(0,150)");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Credit Card Number ']/following-sibling::input")));
		
		//Credit Card number
		WebElement creditCardNumber = driver.findElement(By.xpath("//div[text()='Credit Card Number ']/following-sibling::input"));
		creditCardNumber.clear();
		creditCardNumber.sendKeys("123456789123456");
		
		//CVV code
		driver.findElement(By.xpath("//div[text()='CVV Code ']/following-sibling::input")).sendKeys("1234");
		
		//Name On Card
		driver.findElement(By.xpath("//div[text()='Name on Card ']/following-sibling::input")).sendKeys("Akshay");
		
		//Apply cupon
		driver.findElement(By.xpath("//div[text()='Apply Coupon ']/following-sibling::input")).sendKeys("Ak55");
		
		//Submit cupon
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='* Invalid Coupon']")));
		
		//Invalid cupon error message
		boolean errorMsg = driver.findElement(By.xpath("//p[text()='* Invalid Coupon']")).isDisplayed();
		Assert.assertTrue(errorMsg);
		
		//Select Country - Autosuggestive Dropdown - handle with Actions class
		actions.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), countryName).build().perform();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		
		driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
		
		//Place order
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		
		//4th page - order sumbitted page - Verify the message.
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
				
		
		Thread.sleep(3000);
		driver.close();
	}
	
}
