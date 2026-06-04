package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class HomePage {

    WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

@FindBy(xpath = "//span[normalize-space()='Login']")
WebElement loginButton;

    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(loginButton));
        loginButton.click();
    }
}
