package com.tutorialsninja.demo.pages;

import com.tutorialsninja.demo.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LaptopsAndNotebooksPage extends Utility {

    @CacheLookup
    @FindBy(id = "input-sort")
    WebElement sortDropdown;

    @CacheLookup
    @FindBy(xpath = "//p[@class='price']")
    List<WebElement> productPrices;

    @CacheLookup
    @FindBy(xpath = "//h4[@class='caption']/a")
    List<WebElement> productNames;

    // ------------------ Select sort option ------------------
    public void selectSortBy(String option) {
        selectByVisibleTextFromDropDown(sortDropdown, option);
    }

    // ------------------ Verify price sorted High → Low ------------------
    public boolean isProductPriceSortedHighToLow() {

        List<Double> originalList = new ArrayList<>();

        for (WebElement price : productPrices) {
            // price format example: "$602.00"
            String p = price.getText().replace("$", "").replace(",", "").trim();
            originalList.add(Double.parseDouble(p));
        }

        List<Double> sortedList = new ArrayList<>(originalList);
        sortedList.sort(Collections.reverseOrder());

        return originalList.equals(sortedList);
    }

    // ------------------ Select product by name ------------------
    public void selectProduct(String product) {
        for (WebElement item : productNames) {
            if (item.getText().equalsIgnoreCase(product)) {
                clickOnElement(item);
                break;
            }
        }

    }
    public String getLaptopsAndNotebooksText() {
        return getTextFromElement(headingText);
    }
    @FindBy(xpath = "//h2[normalize-space()='Laptops & Notebooks']")
    WebElement headingText;
}

