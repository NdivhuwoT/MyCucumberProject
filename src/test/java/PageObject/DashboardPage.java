package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DashboardPage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//span[normalize-space()='Menu']")
    WebElement menuButton;

    public void verifyMenuButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(menuButton));
        menuButton.isDisplayed();
    }

    public void clickMenuButton() {
        menuButton.click();
    }


}
