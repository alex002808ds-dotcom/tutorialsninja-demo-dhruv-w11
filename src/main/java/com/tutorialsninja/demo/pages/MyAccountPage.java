package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage extends Utility {

    public MyAccountPage() {
        PageFactory.initElements(driver, this);
    }

    // ---------- Locators ----------
    @FindBy(xpath = "//span[contains(text(),'My Account')]")
    WebElement myAccountLink;

    @FindBy(xpath = "//a[text()='Register']")
    WebElement registerLink;

    @FindBy(xpath = "//a[text()='Login']")
    WebElement loginLink;

    @FindBy(xpath = "//a[text()='Logout']")
    WebElement logoutLink;

    @FindBy(xpath = "//h1")
    WebElement headingText;

    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement continueButton;

    // ---------- Methods ----------
    public void clickOnMyAccountLink() {
        clickOnElement(myAccountLink);
    }

    public void selectMyAccountOptions(String option) {
        clickOnElement(driver.findElement(org.openqa.selenium.By.linkText(option)));
    }

    public String getPageHeadingText() {
        return getTextFromElement(headingText);
    }

    public void clickOnLoginButton() {
        clickOnElement(loginLink);
    }

    public void clickOnContinueButton() {
        clickOnElement(continueButton);
    }
}