package com.tutorialsninja.demo.steps;

import com.tutorialsninja.demo.pages.DesktopsPage;
import com.tutorialsninja.demo.pages.HomePage;
import com.tutorialsninja.demo.pages.ProductPage;
import com.tutorialsninja.demo.pages.ShoppingCartPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class DesktopSteps {

    HomePage homePage = new HomePage();
    DesktopsPage desktopsPage = new DesktopsPage();
    ProductPage productPage = new ProductPage();
    ShoppingCartPage shoppingCartPage = new ShoppingCartPage();

    // --------------------- Scenario 1 -------------------------
    @When("Mouse hover on Desktops Tab and click")
    public void mouseHoverOnDesktopsTabAndClick() {
        homePage.hoverAndClickSubMenu("Desktop", "Show AllDesktops");
    }

    @When("Click on Desktop menu {string}")
    public void clickOnShowAllDesktops(String menuOption) {
        homePage.selectMenu(menuOption);
    }

    @When("Select Desktop Sort By position {string}")
    public void selectSortByPosition(String sortOption) {
        desktopsPage.selectSortBy(sortOption);
    }

    @Then("Verify the Desktop products are arranged in Descending order")
    public void verifyProductsArrangedInDescendingOrder() {
        Assert.assertTrue(desktopsPage.isProductListSortedDescending(),
                "Desktop products are NOT sorted Z-A!");
    }

    // --------------------- Scenario 2 (Outline) -------------------------
    @When("Mouse hover on Desktop Currency Dropdown and click")
    public void mouseHoverOnCurrencyDropdownAndClick() {
        homePage.dropdownCurrency();
    }

    @When("Mouse hover on Desktop {string} currency and click")
    public void mouseHoverOnCurrencyAndClick(String currency) {
        homePage.sterlingPound();
    }

    @When("Select Desktop product {string}")
    public void selectDesktopProduct(String productName) {
        desktopsPage.selectProduct(productName);
    }

    @Then("Verify the Desktop product text {string}")
    public void verifyTheTextProduct(String expectedProductText) {
        Assert.assertEquals(productPage.getProductTitle(), expectedProductText,
                "Desktop product title mismatch!");
    }

    @When("Enter Desktop Qty {string}")
    public void enterQty(String qty) {
        productPage.enterQuantity(qty);
    }

    @Then("Verify the Desktop success message {string}")
    public void verifyTheSuccessMessage(String expectedMessage) {
        Assert.assertTrue(productPage.getSuccessMessage().contains(expectedMessage),
                "Desktop success message not matching!");
    }

    @When("Click on Desktop link {string} in success message")
    public void clickOnLinkInSuccessMessage(String linkText) {
        productPage.clickOnSuccessMessageLink(linkText);
    }

    @Then("Verify the Desktop page text {string}")
    public void verifyPageHeaderText(String expectedText) {
        Assert.assertTrue(shoppingCartPage.getPageTitle().contains(expectedText),
                "Desktop header text mismatch!");
    }

    @Then("Verify the Desktop Product name {string}")
    public void verifyDesktopProductName(String expectedProduct) {
        Assert.assertEquals(shoppingCartPage.getProductName(), expectedProduct,
                "Desktop product name mismatch!");
    }

    @Then("Verify the Desktop Model {string}")
    public void verifyDesktopModel(String expectedModel) {
        Assert.assertEquals(shoppingCartPage.getModel(), expectedModel,
                "Desktop model mismatch!");
    }

    @Then("Verify the Desktop Total {string}")
    public void verifyDesktopTotal(String expectedTotal) {
        Assert.assertEquals(shoppingCartPage.getTotalPrice(), expectedTotal,
                "Desktop total price mismatch!");
    }
}
