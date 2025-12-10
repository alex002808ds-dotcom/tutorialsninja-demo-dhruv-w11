package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends Utility {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "input-email")
    WebElement emailInput;

    @FindBy(id = "input-password")
    WebElement passwordInput;

    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginButton;


    public void enterEmail(String text) {
        sendTextToElement(emailInput, text);
    }

    public void enterPassword(String text) {
        sendTextToElement(passwordInput, text);
    }

    public void clickOnLoginButton() {
        clickOnElement(loginButton);
    }
}
