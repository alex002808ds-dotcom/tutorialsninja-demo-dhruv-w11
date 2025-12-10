package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage extends Utility {

    public ProductPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1")
    WebElement productTitle;

    @FindBy(id = "input-quantity")
    WebElement quantityField;

    @FindBy(id = "button-cart")
    WebElement addToCartButton;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement successMessage;

    // Product Title
    public String getProductTitle() {
        return getTextFromElement(productTitle);
    }

    // Enter quantity
    public void enterQuantity(String qty) {
        clearTextFromField((By) quantityField);
        sendTextToElement(quantityField, qty);
    }

    // Click button
    public void clickButton(String buttonName) {
        switch (buttonName) {
            case "Add to Cart":
                clickOnElement(addToCartButton);
                break;
            default:
                System.out.println("Invalid button name!");
        }
    }

    // Success message
    public String getSuccessMessage() {
        return getTextFromElement(successMessage);
    }

    // Click link in success message
    public void clickOnSuccessMessageLink(String linkText) {
        clickOnElement(By.id("//a[contains(text(),'" + linkText + "')]"));
    }
}