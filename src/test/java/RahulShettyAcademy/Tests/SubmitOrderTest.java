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
//import RahulShettyAcademy.pageobjects.RegistrationPage;

public class SubmitOrderTest extends BaseTest {
	
    @Test(enabled = true, dataProvider = "getData", groups = {"Purchase"}, priority = 1)
    public void submitOrder(HashMap<String,String> input) throws Exception {  //Here we are receiving input from HashMap - avoids writting multiple parameters
		
//    	//Registration
//    	RegistrationPage registrationPage = new RegistrationPage(driver);
//		registrationPage.completeRegistration(
//				input.get("firstName"),
//				input.get("lastName"),
//				input.get("email"),
//				input.get("phoneNumber"),
//				input.get("occupation"),
//				input.get("gender"),
//				input.get("password"),
//				input.get("confirmPassword")
//		);
    	
		//Login
		//Instead of creating new object for every page here just encapsulate it in methods in respective pages
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		
		//List all the products on product catalogue page
		//productCatalogue.getProductList();
		
		//Add to cart a product
		productCatalogue.addProductToCart(input.get("productName"));
				
		//Click on Cart
		//Written in AbstractComponents class though we can access it with productCatalogue object as ProductCatalogue extends AbstractComponents class
		CartPage cartPage = productCatalogue.goToCartPage(); 
				
		//Verify products displayed on cart page
		boolean match = cartPage.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		
		//Checkout
		CheckoutPage checkoutPage = cartPage.goToCheckout();
				
		//Enter payment details
		checkoutPage.enterPaymentDetails(input.get("creditCardNumber"), input.get("cvvNumber"), input.get("cardHolderName"));
		
		//Select country
		checkoutPage.selectCountry(input.get("countryName"));
		
		//Submit order
		ConfirmationPage confirmationPage = checkoutPage.placeOrder();
		
		//Veify the order confirm message
		String orderConfirmationMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase(input.get("orderConfirmationMessage")));
	}
    
    //To verify ZARA COAT 3 is displaying in orders page
    @Test(enabled = true, dataProvider = "getData" , dependsOnMethods = {"submitOrder"}, priority = 2) //this method is depend on submitOrder method
    public void orderHistoryTest(HashMap<String,String> input) {
    	
    	//ZARA COAT 3
    	ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
    	OrdersPage ordersPage = productCatalogue.goToOrdersPage();
    	boolean match = ordersPage.verifyOrderDisplay(input.get("productName"));
    	Assert.assertTrue(match);
    } 
    
    //Drive the data from json file with HashMap DataProvider
    @DataProvider
    public Object[][] getData() throws Exception {
    	    	
    	//Fetch JSON data and store it into a List of HashMaps
    	List<HashMap<String,String>> data = getJsonDataToMap("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\test\\java\\RahulShettyAcademy\\Data\\PurchaseOrder.json");
    	
    	/*Returns list of HashMaps in a two-dimensional Object array for TestNG.
    	 *No hardcoded data - all the data is nicely placed in one json file
    	 *So that even business people, devlopers or anyone can share you the data in form of json.
    	 *Our framework is intelligent to read that data and do all the neccessary actions
    	 *and finally we are implementing in the hashmap dataprovider */
    	return new Object[][] {{data.get(0)},{data.get(1)},{data.get(2)}};    	
    }  
    
}
