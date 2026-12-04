package RahulShettyAcademy.pageobjects;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		
		super(driver); //To access properties of AbstractComponents class
		//initialization code
		//Assign driver(Scope is limited to this constructor only thats why we need to assign it to local class variable for further use) to local class variable from StandAloneTest class
		this.driver = driver;
		
		//Written inside the constructor - becoz we are telling before you touch anything in this class this method is the first thing to execute
		PageFactory.initElements(driver, this); //It will initialize all page factory elements, this - refers current class driver
	}
	
	//General way of constructing elements
	//WebElement userEmail = driver.findElement(By.id("userEmail"));
	
	//PageFactory - a design pattern - When initElements() method gets called all the page object webelements will be constructed like general way
	//PageFactory is exclusively for driver.findElement construction but not for webelement.findelement construction
	//page object webelements
	//First element 
	@FindBy(id = "userEmail")
	WebElement userEmail;
	
	//How this @FindBy annotation knows about driver ?
	//There is one method called initElements() which we have to write first which will take care of constructing that using driver argument what you send in the method
	
	//Second element
	@FindBy(id = "userPassword")
	WebElement passwordEle;
	
	//Third element
	@FindBy(id = "login")
	WebElement submit;
	
	//Invalid login credentials - grab error message
	@FindBy(css = "[class*='flyInOut']")
	WebElement errorMessag;
	
	
	//Action methods
	public ProductCatalogue loginApplication(String email,String password) { 
		
		waitForWebelementToAppear(userEmail);
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		
		//Instead of creating object of every page class in main test class, create object here when you want to move to next page
		return new ProductCatalogue(driver);
	}
	
	public void goTo() throws IOException {	 //Get URL(A global property) from properties file
		Properties properties = new Properties();
		FileInputStream fis = new FileInputStream("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\main\\java\\RahulShettyAcademy\\Resources\\GlobalData.properties");
		properties.load(fis);
		final String url = properties.getProperty("url");
		driver.get(url);
	}
	
	public String getErrorMessage() {
		
		waitForWebelementToAppear(errorMessag);
		return errorMessag.getText();
	}
	
}
