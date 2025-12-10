package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DesktopsPage extends Utility {

    @CacheLookup
    @FindBy(id = "input-sort")
    WebElement sortDropdown;

    @CacheLookup
    @FindBy(xpath = "//div[@class='caption']/h4/a")
    List<WebElement> productList;

    // --------------- Select sort ----------------
    public void selectSortBy(String sortOption) {
        selectByVisibleTextFromDropDown(sortDropdown, sortOption);
    }

    // --------------- Validate descending order Z-A ----------------
    public boolean isProductListSortedDescending() {
        List<String> originalList = new ArrayList<>();

        for (WebElement product : productList) {
            originalList.add(product.getText());
        }

        List<String> sortedList = new ArrayList<>(originalList);
        sortedList.sort(Collections.reverseOrder());

        return originalList.equals(sortedList);
    }

    // --------------- Click product ----------------
    public void selectProduct(String productName) {
        for (WebElement product : productList) {
            if (product.getText().equalsIgnoreCase(productName)) {
                clickOnElement(product);
                break;
            }
        }

    }
    public String getDesktopsText() {
        return getTextFromElement(headingText);
    }
    @FindBy(xpath = "//h2[normalize-space()='Desktops']")
    WebElement headingText;
}
