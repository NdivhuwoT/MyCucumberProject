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

    @FindBy(xpath ="//div[contains(@class,'admin-sidebar')]//button[4]")
    WebElement groupButton;

    @FindBy(xpath = "//button[normalize-space()='+ Create New Group']")
    WebElement createNewGroupButton;

    @FindBy(name = "name")
    WebElement newGroupName;

    @FindBy(name = "description")
    WebElement description;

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

    public void clickCreateNewGroupButton() {
        new WebDriverWait(driver,  Duration.ofSeconds(10)).until(elementToBeClickable(createNewGroupButton));
        createNewGroupButton.click();
    }

    public void enterGroupName(String groupName) {
        newGroupName.clear();
        newGroupName.sendKeys(groupName);
    }

    public void enterGroupDescription(String groupDescription) {
        description.click();
        description.clear();
        description.sendKeys(groupDescription);
    }

    public void enterGroupYear(String Year) {
        groupYear.clear();
        groupYear.sendKeys(Year);
    }

    public void enterGroupMaxCapacity(String Capacity) {
        groupMaxCapacity.clear();
        groupMaxCapacity.sendKeys(Capacity);
    }
}
