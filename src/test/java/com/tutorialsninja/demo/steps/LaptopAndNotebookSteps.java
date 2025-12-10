package com.tutorialsninja.demo.steps;

import com.tutorialsninja.demo.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LaptopAndNotebookSteps {

    HomePage homePage = new HomePage();
    LaptopsAndNotebooksPage laptopsPage = new LaptopsAndNotebooksPage();
    ProductPage productPage = new ProductPage();
    ShoppingCartPage shoppingCartPage = new ShoppingCartPage();
    CheckoutPage checkoutPage = new CheckoutPage();

    // ---------------- Scenario 1 ----------------
    @When("Navigate to Laptop & Notebook menu {string}")
    public void navigateToLaptopMenu(String menu) {
        homePage.hoverAndClickSubMenu(menu, "Show AllLaptops & Notebooks");
    }

    @And("Click on Laptop menu {string}")
    public void clickOnShowAllLaptopsAndNotebooks(String menu) {
        homePage.selectMenu(menu);
    }

    @And("Select Laptop Sort By {string}")
    public void selectSortByOption(String sortOption) {
        laptopsPage.selectSortBy(sortOption);
    }

    @Then("Verify the Laptop product price is arranged from High to Low")
    public void verifyProductPriceHighToLow() {
        Assert.assertTrue(laptopsPage.isProductPriceSortedHighToLow(),
                "Laptop product prices are NOT sorted High to Low!");
    }

    // ---------------- Scenario 2 ----------------
    @When("Select Laptop Product {string}")
    public void selectProduct(String productName) {
        laptopsPage.selectProduct(productName);
    }

    @Then("Verify the Laptop product text {string}")
    public void verifyProductText(String expectedText) {
        Assert.assertEquals(productPage.getProductTitle(), expectedText,
                "Laptop product title mismatch!");
    }

    @Then("Verify the Laptop message {string}")
    public void verifyMessage(String expectedMessage) {
        Assert.assertTrue(productPage.getSuccessMessage().contains(expectedMessage),
                "Laptop message not displayed as expected!");
    }

    @And("Click on link in Laptop success message {string}")
    public void clickLinkInSuccessMessage(String linkText) {
        productPage.clickOnSuccessMessageLink(linkText);
    }

    @Then("Verify the Laptop page text {string}")
    public void verifyPageText(String expectedText) {
        Assert.assertTrue(shoppingCartPage.getPageTitle().contains(expectedText),
                "Laptop page title mismatch!");
    }

    @And("Verify the Laptop Product name {string}")
    public void verifyLaptopProductName(String expectedProduct) {
        Assert.assertEquals(shoppingCartPage.getProductName(), expectedProduct,
                "Laptop product name mismatch!");
    }

    @When("Change Laptop Quantity {string}")
    public void changeQuantity(String qty) {
        shoppingCartPage.changeQuantity(qty);
    }

    @And("Click on Laptop {string} button")
    public void clickButtonInCart(String buttonName) {
        shoppingCartPage.clickButton(buttonName);
    }

    @And("Verify the Laptop Total {string}")
    public void verifyTotalPrice(String expectedTotal) {
        Assert.assertEquals(shoppingCartPage.getTotalPrice(), expectedTotal,
                "Laptop total price mismatch!");
    }

    @When("Click on Checkout button {string}")
    public void clickCheckoutButton(String buttonName) {
        checkoutPage.clickButton(buttonName);
    }

    @Then("Verify the Checkout page text {string}")
    public void verifyCheckoutText(String expectedText) {
        Assert.assertTrue(checkoutPage.getPageHeaderText().contains(expectedText),
                "Checkout text mismatch!");
    }

    @When("Click on Checkout radio button {string}")
    public void clickRadioButton(String option) {
        checkoutPage.selectRadioButton(option);
    }

    @And("Fill Laptop mandatory fields")
    public void fillMandatoryFields() {
        checkoutPage.fillMandatoryFields();
    }

    @And("Add Laptop comments about your order")
    public void addComments() {
        checkoutPage.addComments("Please deliver between 9am-5pm");
    }

    @And("Check Laptop Terms & Conditions checkbox")
    public void checkTermsAndConditions() {
        checkoutPage.checkTermsAndConditions();
    }
}

