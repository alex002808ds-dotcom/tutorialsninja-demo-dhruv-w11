package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ComponentsPage extends Utility {

    public ComponentsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h4/a")
    List<WebElement> productNames;

    @FindBy(id = "input-sort")
    WebElement sortByDropdown;

    @FindBy(tagName = "h2")
    WebElement componentsHeader;

    public void selectSortBy(String option) {
        selectByVisibleTextFromDropDown(sortByDropdown, option);
    }

    public void selectProduct(String productName) {
        for (WebElement e : productNames) {
            if (e.getText().equalsIgnoreCase(productName)) {
                clickOnElement(e);
                break;
            }
        }
    }

    public String getComponentsText() {
        return getTextFromElement(componentsHeader);
    }
}