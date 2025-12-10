package com.tutorialsninja.demo.steps;

import com.tutorialsninja.demo.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class MyAccountsSteps {

    HomePage homePage = new HomePage();
    MyAccountPage myAccountPage = new MyAccountPage();
    RegisterPage registerPage = new RegisterPage();
    LoginPage loginPage = new LoginPage();
    AccountSuccessPage accountSuccessPage = new AccountSuccessPage();
    AccountLogoutPage logoutPage = new AccountLogoutPage();

    // -------------------- COMMON STEPS -------------------------

    @When("Click on My Account Link")
    public void clickOnMyAccountLink() {
        homePage.clickOnMyAccountLink();
    }

    @And("Call selectMyAccountOptions method with {string}")
    public void callSelectMyAccountOptionsMethodWith(String option) {
        homePage.selectMyAccountOptions(option);
    }

    @Then("Verify the text {string}")
    public void verifyTheText(String expectedText) {
        Assert.assertEquals(myAccountPage.getPageHeadingText(), expectedText, "Page text mismatch!");
    }

    // -------------------- REGISTER PAGE ------------------------

    @And("Enter First Name")
    public void enterFirstName() {
        registerPage.enterFirstName("Dhruval");
    }

    @And("Enter Last Name")
    public void enterLastName() {
        registerPage.enterLastName("Soni");
    }

    @And("Enter Email")
    public void enterEmail() {
        registerPage.enterEmail("dhruval" + System.currentTimeMillis() + "@gmail.com");
    }

    @And("Enter Telephone")
    public void enterTelephone() {
        registerPage.enterTelephone("9876543210");
    }

    @And("Enter Password")
    public void enterPassword() {
        registerPage.enterPassword("123456");
    }

    @And("Enter Password Confirm")
    public void enterPasswordConfirm() {
        registerPage.enterConfirmPassword("123456");
    }

    @And("Select Subscribe Yes radio button")
    public void selectSubscribeYesRadioButton() {
        registerPage.selectSubscribeYes();
    }

    @And("Click on Privacy Policy checkbox")
    public void clickOnPrivacyPolicyCheckbox() {
        registerPage.clickOnPrivacyPolicyCheckBox();
    }

    @And("Click on Continue button after registration")
    public void clickOnContinueButtonAfterRegistration() {
        registerPage.clickOnContinueBtn();
    }

    @Then("Verify the message {string}")
    public void verifyTheMessage(String expectedMsg) {
        Assert.assertEquals(accountSuccessPage.getAccountSuccessHeading(), expectedMsg,
                "Account creation message mismatch!");
    }

    // -------------------- LOGIN AND LOGOUT ----------------------

    @And("Enter Email address")
    public void enterEmailAddress() {
        loginPage.enterEmail("yourRegisteredEmail@gmail.com"); // update with real test email
    }

    @And("Enter Password for login")
    public void enterPasswordLogin() {
        loginPage.enterPassword("123456");
    }

    @And("Click on Login button")
    public void clickOnLoginButton() {
        loginPage.clickOnLoginButton();
    }

    @Then("Verify the text on My Account page {string}")
    public void verifyTextOnPage(String expectedText) {
        Assert.assertEquals(myAccountPage.getPageHeadingText(), expectedText, "Text mismatch!!");
    }

    @Then("Verify the text \"Account Logout\"")
    public void verifyLogoutText() {
        Assert.assertEquals(logoutPage.getLogoutHeadingText(), "Account Logout", "Logout text mismatch!");
    }

    @And("Click on Continue button after logout")
    public void clickOnContinueButtonAfterLogout() {
        logoutPage.clickOnContinueButton();
    }


}