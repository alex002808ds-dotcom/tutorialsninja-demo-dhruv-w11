package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage extends Utility {

    public HomePage() {
        PageFactory.initElements(driver, this);
    }
    Actions actions = new Actions(driver);

    @FindBy(linkText = "Desktops")
    WebElement desktopsTab;

    @FindBy(linkText = "Laptops & Notebooks")
    WebElement laptopsAndNotebooksTab;

    @FindBy(linkText = "Components")
    WebElement componentsTab;
    private By myAccountLink = By.xpath("//span[text()='My Account']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }


    // MOUSE HOVER METHODS
    public void mouseHoverOnDesktopsAndClick() {
        mouseHoverToElementAndClick(desktopsTab);
    }

    public void mouseHoverOnLaptopsAndNotebooksAndClick() {
        mouseHoverToElementAndClick(laptopsAndNotebooksTab);
    }

    public void mouseHoverOnComponentsAndClick() {
        mouseHoverToElementAndClick(componentsTab);
    }


    // SELECT MENU FROM DROPDOWN
    public void selectMenu(String menu) {
        clickOnElement(driver.findElement(By.linkText(menu)));
    }

    public void mouseHoverOnTopMenuTab(WebDriver driver, WebElement menuTab) {
        Actions actions = new Actions(driver);
        actions.moveToElement(menuTab).perform();
    }

    public void selectMyAccountOptions(String option) {
        List<WebElement> accountOptions = driver.findElements(By.xpath("//div[@id='account-account']//a"));

        for (WebElement opt : accountOptions) {
            if (opt.getText().equalsIgnoreCase(option)) {
                opt.click();
                break;
            }
        }
    }

    public void clickOnMyAccountLink() {
        driver.findElement(myAccountLink).click();
    }
    public void hoverAndClickSubMenu(String menuName, String subMenuName) {

        // Hover main menu
        WebElement menu = driver.findElement(
                By.xpath("//a[normalize-space()='" + menuName + "']")
        );
        waitForVisible(menu);
        mouseHoverToElement(menu);


        // Click submenu
        WebElement submenu = driver.findElement(
                By.xpath("//a[normalize-space()='" + subMenuName + "']")
        );
        waitForClickable(submenu);
        submenu.click();
    }
    public void dropdownCurrency() {
        actions.moveToElement(currencyDropdown).click().perform();
    }

    public void sterlingPound() {
        actions.moveToElement(poundSterling).click().perform();
    }
    @FindBy(xpath = "//form[@id='form-currency']//button")
    WebElement currencyDropdown;

    @FindBy(xpath = "//button[@name='GBP']")
    WebElement poundSterling;
}


