package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountSuccessPage extends Utility {

    public AccountSuccessPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1")
    WebElement successHeading;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement continueButton;

    public String getAccountSuccessHeading() {
        return getTextFromElement(successHeading);
    }

    public void clickOnContinueButton() {
        clickOnElement(continueButton);
    }
}