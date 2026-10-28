package RahulShettyAcademy.Tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest{
	
	String productName = "ZARA COAT 3"; 
	String userEmail = "akshay55@gmail.com";
	String password = "Akshay@12345";
	
    @Test(groups = {"ErrorHandling"}, priority = 1, retryAnalyzer = RahulShettyAcademy.TestComponents.Retry.class)
    public void loginErrorValidation() throws Exception {
    
    	//invalid credentials
		String userEmail = "akshay555@gmail.com";
		String password = "Akshay@123455";
				
		landingPage.loginApplication(userEmail, password);

		Assert.assertEquals(landingPage.getErrorMessage(),"Incorrect email r password.");
	}
    
    //Negative test case
    @Test(priority = 2)
    public void productErrorValidation() {
    	
    	ProductCatalogue productCatalogue = landingPage.loginApplication(userEmail, password);
    	productCatalogue.getProductList();
    	productCatalogue.addProductToCart(productName);
    	CartPage cartPage = productCatalogue.goToCartPage(); 
    	boolean match = cartPage.verifyProductDisplay("ZARA COAT 33"); //Invalid product name
    	Assert.assertFalse(match);  
    }
    
}
