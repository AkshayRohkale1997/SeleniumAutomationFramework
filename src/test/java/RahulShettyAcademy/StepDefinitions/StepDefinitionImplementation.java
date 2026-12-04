package RahulShettyAcademy.StepDefinitions;

import org.testng.Assert;
import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageobjects.CartPage;
import RahulShettyAcademy.pageobjects.CheckoutPage;
import RahulShettyAcademy.pageobjects.ConfirmationPage;
import RahulShettyAcademy.pageobjects.LandingPage;
import RahulShettyAcademy.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public CheckoutPage checkoutPage;
	public ConfirmationPage confirmationPage;
	
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws Exception {
		landingPage = launchApplication();	
	}
	
	@Given("^I Logged in with username (.+) and password (.+)$")  //^----$ represents regular expression
	public void Logged_in_with_username_and_password(String username, String password) {
		productCatalogue = landingPage.loginApplication(username,password);
	}
	
	@When("^I add product (.+) to Cart$")
	public void I_add_product_from_Cart(String productName) {
		productCatalogue.addProductToCart(productName);
	}
	
	@When("^I add product (.+) to Cart and checkout$")
	public void I_add_product_to_Cart_and_checkout(String productName) {
		productCatalogue.addProductToCart(productName);
		cartPage = productCatalogue.goToCartPage();
		boolean matchProduct = cartPage.verifyProductDisplay(productName);
    	Assert.assertTrue(matchProduct);
    	checkoutPage = cartPage.goToCheckout();
	}
	
	@And("^Checkout (.+) and submit the order$")
	public void Checkout_and_submit_the_order(String productName) {
		cartPage = productCatalogue.goToCartPage();
		boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		checkoutPage = cartPage.goToCheckout();
		checkoutPage.enterPaymentDetails("123456789012345","1234","Akshay");
		checkoutPage.selectCountry("India");
		confirmationPage = checkoutPage.placeOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void Message_displayed_on_ConfirmationPage(String string) {
		String orderConfirmationMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then("{string} message is displayed on Login Page")
	public void Message_is_displayed_Login_Page(String string) {
		Assert.assertEquals(landingPage.getErrorMessage(),string);
		driver.close();
	}
	
	@Then("^Correct product (.+) is added into Cart$")
	public void Correct_product_is_added_into_Cart(String productName) {
		cartPage = productCatalogue.goToCartPage();
		boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		driver.close();
	}
	
	@Then("^Enter invalid cupon (.+) and validate cupon error$")
	public void Enter_invalid_cupon_and_validate_cupon_error(String cuponCode) {
		boolean matchCupon = checkoutPage.invalidCuponValidation(cuponCode);
		Assert.assertTrue(matchCupon);
		driver.close();
	}
	
}
