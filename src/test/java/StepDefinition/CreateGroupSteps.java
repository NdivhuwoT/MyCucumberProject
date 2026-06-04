package StepDefinition;


import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class CreateGroupSteps extends Base {

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {

        homePage.clickLoginButton();

    }
    @And("I enter email (.*)$")
    public void iEnterEmail(String email) {

        loginPage.enterEmail(email);

    }

    @And("I enter password (.*)$")
    public void iEnterPassword(String password) {

        loginPage.enterPassword(password);

    }

    @When("I click login button")
    public void iClickLoginButton() {

        loginPage.clickSubmitLoginButton();

    }

    @Then("i should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {

        dashboardPage.verifyMenuButton();

    }

    @And("I click on menu")
    public void iClickOnMenu() {

        dashboardPage.clickMenuButton();

    }

    @And("I click on the admin panel")
    public void iClickOnTheAdminPanel() {

        dashboardPage.clickAdminPanel();

    }

    @And("I click on the groups tab")
    public void iClickOnTheGroupsTab() {

        adminPanelPage.clickGroupButtonTab();

    }

    @And("I click on the create group button")
    public void iClickOnTheCreateGroupButton() {

        adminPanelPage.clickCreateNewGroupButton();

    }

    @And("I enter group name (.*)$")
    public void iEnterGroupNameGroupName(String groupName) {

        adminPanelPage.enterGroupName(groupName);

    }

    @And("I enter group description (.*)$")
    public void iEnterGroupDescriptionGroupDescription(String groupDescription) {

        adminPanelPage.enterGroupDescription(groupDescription);

    }

    @And("I enter year (.*)$")
    public void iEnterYearYear(String year) {

        adminPanelPage.enterGroupYear(year);

    }

    @And("I enter max capacity (.*)$")
    public void iEnterMaxCapacityMaxCapacity(String maxCapacity) {

        adminPanelPage.enterGroupMaxCapacity(maxCapacity);

    }

    @And("I enter start date (.*)$")
    public void iEnterStartDateStartDate(String startDate) {

    }

    @And("I enter end date (.*)$")
    public void iEnterEndDateEndDate(String endDate) {

    }

    @When("I finally click on the create group button")
    public void iFinallyClickOnTheCreateGroupButton() {

    }

    @Then("i should see the group created successfully")
    public void iShouldSeeTheGroupCreatedSuccessfully() {

    }

    @AfterStep
    public void addScreenshots(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshots = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshots, "image/png", "image");
        }
    }
}
