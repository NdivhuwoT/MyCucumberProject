package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LoginPage {

    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id = "login-email")
    WebElement emailInput;

    @FindBy(id = "login-password")
    WebElement passwordInput;

    @FindBy(id = "login-submit")
    WebElement loginButton;

    public void enterEmail(String email) {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(emailInput));
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickSubmitLoginButton() {
        loginButton.click();
    }

}
