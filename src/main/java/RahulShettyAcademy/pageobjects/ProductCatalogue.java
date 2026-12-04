package RahulShettyAcademy.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		
		super(driver);
		//initialization
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css = ".ng-animation")
	WebElement spinner;    //Loader
	
	//Store locator to wait
	By productsBy = By.cssSelector(".mb-3");
	
	//Add to cartt
	By addToCart = By.cssSelector("div.card-body button:last-of-type");
	
	//Toast message
	By toastMessage = By.cssSelector("#toast-container");
	
	
	//Action methods
	//Get the list of products available on product catalogue page
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(productsBy);
		scrollWindow("120");
		
		return products;
	}
	
	//Select the product by its name
	public WebElement getProductByName(String productName) {
		
		//getProductList();  //Method chaining
		
		WebElement prod = getProductList().stream().filter(product -> product.findElement(By.cssSelector("b")).getText()
		 		          .equals(productName)).findFirst().orElse(null);
		return prod;	
	}
	
	//Add product to cart
	public void addProductToCart(String productName) {
		
	    //waitForElementToAppear(toastMessage);
		waitForWebelementToDisappear(spinner);
		
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();  //here we cant apply pagefactory within webelement.findelement
	    
		//waitForElementToAppear(toastMessage);
	    //waitForWebelementToDisappear(spinner);
	}
}
