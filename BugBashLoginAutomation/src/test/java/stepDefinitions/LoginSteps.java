package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import java.time.Duration;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        driver.get("https://bugbash.syook.com"); // your login URL
    }

    @When("the user enters valid username and password")
    public void validCredentials() {
        loginPage.enterUsername("admin@shophub.com");
        loginPage.enterPassword("admin123");
    }

    @When("the user enters invalid username or password")
    public void invalidCredentials() {
        loginPage.enterUsername("invalid@shophub.com");
        loginPage.enterPassword("wrongpass");
    }

    @And("clicks on the login button")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Then("the user should be redirected to the dashboard")
    public void successCheck() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the element containing "ShopHub Pro" is visible
        WebElement shopHubProText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='ShopHub Pro']"))
        );

        // Assert that the text is displayed
        Assert.assertTrue("ShopHub Pro text is not visible on the dashboard", shopHubProText.isDisplayed());
    }

    @Then("an error message should be displayed")
    public void errorCheck() {
        Assert.assertTrue("Error message not displayed", loginPage.isLoginErrorDisplayed());
    }
}
