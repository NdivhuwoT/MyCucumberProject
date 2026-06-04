package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class DashboardPage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//span[normalize-space()='Menu']")
    WebElement menuButton;

    @FindBy(xpath = "//button[@class='nav-dropdown-item']//span[contains(text(),'Admin Panel')]")
    WebElement adminPanel;

    public void verifyMenuButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOf(menuButton));
        menuButton.isDisplayed();
    }

    public void clickMenuButton() {
        menuButton.click();
    }

    public void clickAdminPanel() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(adminPanel));
        adminPanel.click();
    }


}
