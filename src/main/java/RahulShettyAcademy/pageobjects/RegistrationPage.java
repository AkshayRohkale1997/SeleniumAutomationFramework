package RahulShettyAcademy.pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import RahulShettyAcademy.AbstractComponents.AbstractComponents;

public class RegistrationPage extends AbstractComponents {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[formcontrolname='firstName']")
    WebElement firstName;

    @FindBy(css = "input[formcontrolname='lastName']")
    WebElement lastName;

    @FindBy(css = "input[formcontrolname='userEmail']")
    WebElement email;

    @FindBy(css = "input[formcontrolname='userMobile']")
    WebElement mobileNumber;

    @FindBy(css = "select[formcontrolname='occupation']")
    WebElement occupation;

    @FindBy(css = "input[formcontrolname='gender']")
    List<WebElement> genderOptions;

    @FindBy(css = "input[formcontrolname='userPassword']")
    WebElement password;

    @FindBy(css = "input[formcontrolname='confirmPassword']")
    WebElement confirmPassword;

    @FindBy(css = "input[formcontrolname='required']")
    WebElement ageConfirmation;

    @FindBy(id = "login")
    WebElement registerButton;

    By firstNameBy = By.cssSelector("input[formcontrolname='firstName']");

    // Fill in and submit the registration form.
    public void completeRegistration(
            String first,
            String last,
            String emailAddress,
            String phoneNumber,
            String occupationName,
            String gender,
            String passwordValue,
            String confirmPasswordValue) {

        waitForElementToAppear(firstNameBy);

        firstName.sendKeys(first);
        lastName.sendKeys(last);
        email.sendKeys(emailAddress);
        mobileNumber.sendKeys(phoneNumber);

        new Select(occupation).selectByVisibleText(occupationName);

        boolean genderSelected = false;
        for (WebElement genderOption : genderOptions) {
            String optionValue = genderOption.getAttribute("value");

            if (optionValue != null && optionValue.equalsIgnoreCase(gender)) {
                genderOption.click();
                genderSelected = true;
                break;
            }
        }

        if (!genderSelected) {
            throw new IllegalArgumentException(
                    "Gender option not found. Use Male or Female: " + gender);
        }

        password.sendKeys(passwordValue);
        confirmPassword.sendKeys(confirmPasswordValue);

        if (!ageConfirmation.isSelected()) {
            ageConfirmation.click();
        }

        registerButton.click();
    }
}