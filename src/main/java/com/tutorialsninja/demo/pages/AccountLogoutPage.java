package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountLogoutPage extends Utility {

    public AccountLogoutPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(),'Account Logout')]")
    WebElement logoutHeading;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement continueButton;

    public String getLogoutHeadingText() {
        return getTextFromElement(logoutHeading);
    }

    public void clickOnContinueButton() {
        clickOnElement(continueButton);
    }
}