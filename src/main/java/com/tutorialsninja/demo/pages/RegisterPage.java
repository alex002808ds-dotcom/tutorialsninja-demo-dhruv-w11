package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends Utility {

    public RegisterPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "input-firstname")
    WebElement firstName;

    @FindBy(id = "input-lastname")
    WebElement lastName;

    @FindBy(id = "input-email")
    WebElement email;

    @FindBy(id = "input-telephone")
    WebElement telephone;

    @FindBy(id = "input-password")
    WebElement password;

    @FindBy(id = "input-confirm")
    WebElement confirmPassword;

    @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
    WebElement subscribeYesRadio;

    @FindBy(name = "agree")
    WebElement privacyPolicyCheckbox;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;


    public void enterFirstName(String text) {
        sendTextToElement(firstName, text);
    }

    public void enterLastName(String text) {
        sendTextToElement(lastName, text);
    }

    public void enterEmail(String text) {
        sendTextToElement(email, text);
    }

    public void enterTelephone(String text) {
        sendTextToElement(telephone, text);
    }

    public void enterPassword(String text) {
        sendTextToElement(password, text);
    }

    public void enterConfirmPassword(String text) {
        sendTextToElement(confirmPassword, text);
    }

    public void selectSubscribeYes() {
        clickOnElement(subscribeYesRadio);
    }

    public void clickOnPrivacyPolicyCheckBox() {
        clickOnElement(privacyPolicyCheckbox);
    }

    public void clickOnContinueBtn() {
        clickOnElement(continueButton);
    }
}
