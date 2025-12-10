package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage extends Utility {

    public ShoppingCartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(),'Shopping Cart')]")
    WebElement shoppingCartTitle;

    @FindBy(xpath = "//table[@class='table table-bordered']/tbody/tr/td[2]/a")
    WebElement productName;

    @FindBy(xpath = "//table[@class='table table-bordered']/tbody/tr/td[3]")
    WebElement modelName;

    @FindBy(xpath = "//table[@class='table table-bordered']/tbody/tr/td[6]")
    WebElement totalPrice;

    // -------------------- NEW ELEMENTS ADDED ----------------------

    @FindBy(xpath = "//input[contains(@name,'quantity')]")
    WebElement cartQuantityField;

    @FindBy(xpath = "//button[@data-original-title='Update']")
    WebElement updateButton;

    @FindBy(xpath = "//a[contains(text(),'Checkout')]")
    WebElement checkoutButton;

    // -------------------- EXISTING GETTERS ----------------------

    public String getPageTitle() {
        return getTextFromElement(shoppingCartTitle);
    }

    public String getProductName() {
        return getTextFromElement(productName);
    }

    public String getModel() {
        return getTextFromElement(modelName);
    }

    public String getTotalPrice() {
        return getTextFromElement(totalPrice);
    }

    // -------------------- NEW METHODS ADDED ----------------------

    // Change quantity field
    public void changeQuantity(String qty) {
        clearTextFromField((By) cartQuantityField);
        sendTextToElement(cartQuantityField, qty);
    }

    // Click Update / Checkout buttons
    public void clickButton(String buttonName) {
        switch (buttonName) {
            case "Update":
                clickOnElement(updateButton);
                break;

            case "Checkout":
                clickOnElement(checkoutButton);
                break;
        }
    }
}