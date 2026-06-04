package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class AdminPanelPage {

    WebDriver driver;
    public AdminPanelPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath ="//div[contains(@class,'admin-sidebar')]//button[2]")
    WebElement groupButton;

    @FindBy(xpath = "//button[normalize-space()='+ Create New Group']")
    WebElement createNewGroupButton;

    @FindBy(name = "name")
    WebElement groupName;

    @FindBy(name = "description")
    WebElement groupDescription;

    @FindBy(name = "year")
    WebElement groupYear;

    @FindBy(name = "maxCapacity")
    WebElement groupMaxCapacity;

    @FindBy(name = "startDate")
    WebElement groupStartDate;

    @FindBy(name = "endDate")
    WebElement groupEndDate;

    @FindBy(xpath = "//button[normalize-space()='Create Group']")
    WebElement createGroupButton;

    public void clickGroupButtonTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(elementToBeClickable(groupButton));
        groupButton.click();
    }
}
