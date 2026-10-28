package RahulShettyAcademy.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class OrdersPage extends AbstractComponents {
	
	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> productNames;
	
	By productBy = By.cssSelector("tr td:nth-child(3)");
	
	//Action methods
	public boolean verifyOrderDisplay(String productName) {
		
		if(productName.isEmpty()) {
			driver.navigate().refresh();
		}
		
		waitForElementToAppear(productBy);
		
		boolean match = productNames.stream().anyMatch(product -> product.getText()
				.equalsIgnoreCase(productName));
		return match; //true or false
	}
	
	
	
	
	
	
	
	
	
	
}
