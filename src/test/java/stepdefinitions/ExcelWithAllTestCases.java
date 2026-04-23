package stepdefinitions;

import org.testng.Assert;

import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class ExcelWithAllTestCases extends BaseTest {

    LoginPage loginPage;

    @Given("user is on login page")
    public void openPage() {
        loginPage = new LoginPage(driver);
        loginPage.openUrl();
    }

    @When("user enters username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
    }

    @And("clicks on login button")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Then("login result should be {string}")
    public void result(String res) {

        if (res.equalsIgnoreCase("success")) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login Failed");
        } else {
            Assert.assertTrue(loginPage.isLoginFailed(), "Login Should Fail");
        }
    }
}