package RahulShettyAcademy.Tests;

import java.util.HashMap;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ConfirmationPage;
import RahulShettyAcademy.pageobjects.OrdersPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	
	String productName = "ZARA COAT 3";
	String countryName = "India";
	String userEmail = "akshay55@gmail.com";
	String password = "Akshay@12345";
	String creditCardNumber = "123456789012345";
	String cvvNumber = "1234";
	String cardHolderName = "Akshay";
	String cuponCode = "Ak55";
	
    @Test(dataProvider = "getData", groups = {"Purchase"}, priority = 1)
    public void submitOrder(HashMap<String,String> input) throws Exception {  //Here we are receiving input from HashMap - avoids writting multiple parameters
		
		//Login
		//Instead of creating new object for every page here just encapsulate it in methods in respective pages
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		
		//List all the products on product catalogue
		productCatalogue.getProductList();
		
		//Add to cart a product
		productCatalogue.addProductToCart(input.get("product"));
				
		//Click on Cart
		//Written in AbstractComponents class though we can access it with productCatalogue object as ProductCatalogue extends AbstractComponents class
		CartPage cartPage = productCatalogue.goToCartPage(); 
				
		//Verify products displayed on cart page
		boolean match = cartPage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		//Checkout
		CheckoutPage checkoutPage = cartPage.goToCheckout();
				
		//Enter payment details
		boolean errorMsg  = checkoutPage.enterPaymentDetails(creditCardNumber, cvvNumber, cardHolderName, cuponCode);
		Assert.assertTrue(errorMsg);
		
		//Select country
		checkoutPage.selectCountry(countryName);
		
		//Submit order
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		
		//Veify the order confirm message
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
    
    //To verify ZARA COAT 3 is displaying in orders page
    @Test(dependsOnMethods = {"submitOrder"}, priority = 2) //this method is depend on submitOrder method
    public void orderHistoryTest() {
    	
    	//ZARA COAT 3
    	ProductCatalogue productCatalogue = landingPage.loginApplication(userEmail, password);
    	OrdersPage ordersPage = productCatalogue.goToOrdersPage();
    	boolean match = ordersPage.verifyOrderDisplay(productName);
    	Assert.assertTrue(match);
    } 
    
    //Drive the data from json file with HashMap DataProvider
    @DataProvider
    public Object[][] getData() throws Exception {
    	    	
    	/*Returns list of HashMaps - from json file - No hardcoded data - all the data is nicely placed in one json file - so that even business people, devlopers 
    	or anyone can share you the data in form of json and your framework is intelligent to read that data and do all the neccessary actions and finally we are implementing in the hashmap dataprovider */
    	
    	List<HashMap<String,String>> data = getJsonDataToMap("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\test\\java\\RahulShettyAcademy\\Data\\PurchaseOrder.json");
    	
    	return new Object[][] {{data.get(0)},{data.get(1)}};    	
    }  
    
}
