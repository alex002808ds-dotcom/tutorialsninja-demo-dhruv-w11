package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends Utility {

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    // ---------------- Locators ----------------
    @FindBy(xpath = "//h1[contains(text(),'Checkout')]")
    WebElement checkoutTitle;

    @FindBy(xpath = "//h2[contains(text(),'New Customer')]")
    WebElement newCustomerText;

    @FindBy(xpath = "//input[@value='guest']")
    WebElement guestCheckoutRadioButton;

    @FindBy(id = "button-account")
    WebElement continueButton;

    @FindBy(id = "input-payment-firstname")
    WebElement firstName;

    @FindBy(id = "input-payment-lastname")
    WebElement lastName;

    @FindBy(id = "input-payment-email")
    WebElement email;

    @FindBy(id = "input-payment-telephone")
    WebElement telephone;

    @FindBy(id = "input-payment-address-1")
    WebElement address1;

    @FindBy(id = "input-payment-city")
    WebElement city;

    @FindBy(id = "input-payment-postcode")
    WebElement postcode;

    @FindBy(id = "input-payment-country")
    WebElement countryDropdown;

    @FindBy(id = "input-payment-zone")
    WebElement regionDropdown;

    @FindBy(id = "input-comment")
    WebElement commentBox;

    @FindBy(name = "agree")
    WebElement termsCheckbox;

    @FindBy(id = "button-payment-method")
    WebElement paymentContinueButton;

    // ---------------- Methods ----------------
    public String getPageHeaderText() {
        return getTextFromElement(checkoutTitle);
    }

    public void clickButton(String buttonName) {
        switch (buttonName) {
            case "Continue":
                clickOnElement(continueButton);
                break;
            case "Checkout":
                clickOnElement(continueButton);
                break;
        }
    }

    public void selectRadioButton(String option) {
        if (option.equals("Guest Checkout")) {
            clickOnElement(guestCheckoutRadioButton);
        }
    }

    public void fillMandatoryFields() {
        sendTextToElement(firstName, "John");
        sendTextToElement(lastName, "Doe");
        sendTextToElement(email, "johndoe" + generateRandomNumber() + "@mail.com");
        sendTextToElement(telephone, "1234567890");
        sendTextToElement(address1, "123 Main Street");
        sendTextToElement(city, "London");
        sendTextToElement(postcode, "E1 6AN");
        selectByVisibleTextFromDropDown(countryDropdown, "United Kingdom");
        selectByVisibleTextFromDropDown(regionDropdown, "Greater London");
    }

    public void addComments(String comments) {
        sendTextToElement(commentBox, comments);
    }

    public void checkTermsAndConditions() {
        clickOnElement(termsCheckbox);
        clickOnElement(paymentContinueButton);
    }
}