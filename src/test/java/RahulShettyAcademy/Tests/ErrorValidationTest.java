package RahulShettyAcademy.Tests;

import java.util.HashMap;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest{
	
	//Negative test case
    @Test(enabled = true, dataProvider = "getDataForLoginErrorValidation" , groups = {"ErrorHandling"}, retryAnalyzer = RahulShettyAcademy.TestComponents.Retry.class)
    public void loginErrorValidation(HashMap<String,String> input) throws Exception {
				
		landingPage.loginApplication(input.get("invalidEmail"), input.get("invalidPassword"));

		Assert.assertEquals(landingPage.getErrorMessage(), input.get("expectedErrorMessage"));
	}
    
    //Negative test case
    @Test(enabled = true, dataProvider = "getDataForProductErrorValidation", groups = {"ErrorHandling"})
    public void productErrorValidation(HashMap<String,String> input) {
    	
    	ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"),input.get("password"));
    	productCatalogue.addProductToCart(input.get("actualProductName"));
    	CartPage cartPage = productCatalogue.goToCartPage(); 
    	boolean match = cartPage.verifyProductDisplay(input.get("productName"));
    	Assert.assertFalse(match);  
    }
    
    //Cupon code error validation test
    @Test(enabled = true ,dataProvider = "getDataForCuponErrorValidation", groups = {"ErrorHandling"})
    public void cuponErrorValidation(HashMap<String,String> input) {
    	ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
    	productCatalogue.addProductToCart(input.get("productName"));
    	CartPage cartPage = productCatalogue.goToCartPage();
    	boolean matchProduct = cartPage.verifyProductDisplay(input.get("productName"));
    	Assert.assertTrue(matchProduct);
    	CheckoutPage checkoutPage = cartPage.goToCheckout();
    	boolean matchCupon = checkoutPage.invalidCuponValidation(input.get("invalidCuponCode"));
    	Assert.assertTrue(matchCupon);
    }
    
    
    //Drive the data from json file with HashMap DataProvider
    @DataProvider
    public Object[][] getDataForProductErrorValidation() throws Exception {
		
    	//Fetch JSON data and store it into a List of HashMaps
    	List<HashMap<String,String>> data = getJsonDataToMap("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\test\\java\\RahulShettyAcademy\\Data\\ErrorValidation.json");
    	
    	/*Returns list of HashMaps in a two-dimensional Object array for TestNG.
    	 *No hardcoded data - all the data is nicely placed in one json file
    	 *So that even business people, devlopers or anyone can share you the data in form of json.
    	 *Our framework is intelligent to read that data and do all the neccessary actions and finally we are implementing in the hashmap dataprovider */    	
    	return new Object[][] {{data.get(1)},{data.get(2)},{data.get(3)}}; 	
    }
    
    
    @DataProvider
    public Object[][] getDataForLoginErrorValidation() throws Exception {
    	
    	//Fetch JSON data and store it into a List of HashMaps
    	List<HashMap<String,String>> data = getJsonDataToMap("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\test\\java\\RahulShettyAcademy\\Data\\ErrorValidation.json");
    	
    	//Returns list of HashMaps in a two-dimentional Object array for TestNG.
    	return new Object[][] {{data.get(0)}};
    }
    
    
    @DataProvider
    public Object[][] getDataForCuponErrorValidation() throws Exception {
    	
    	//Fetch JSON data and store it into List of HashMaps
    	List<HashMap<String,String>> data = getJsonDataToMap("D:\\Automation\\Workspace2\\SeleniumFrameworkDesign\\src\\test\\java\\RahulShettyAcademy\\Data\\ErrorValidation.json");
    	
    	//Retrun list of HashMaps in a two-dimentional Object array for TestNG
    	return new Object[][] {{data.get(4)}};
    }
    
}
