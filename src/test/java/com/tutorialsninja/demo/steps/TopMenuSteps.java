package com.tutorialsninja.demo.steps;

import com.tutorialsninja.demo.pages.*;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class TopMenuSteps {

    HomePage homePage = new HomePage();
    DesktopsPage desktopsPage = new DesktopsPage();
    LaptopsAndNotebooksPage laptopsPage = new LaptopsAndNotebooksPage();
    ComponentsPage componentsPage = new ComponentsPage();

    //===========================================
    // Desktop Navigation
    //===========================================

    @When("Mouse hover on {string} Tab and click")
    public void mouseHoverOnTabAndClick(String tabName) {

        switch (tabName) {
            case "Desktops":
                homePage.mouseHoverOnDesktopsAndClick();
                break;

            case "Laptops & Notebooks":
                homePage.mouseHoverOnLaptopsAndNotebooksAndClick();
                break;

            case "Components":
                homePage.mouseHoverOnComponentsAndClick();
                break;

            default:
                throw new RuntimeException("Invalid tab: " + tabName);
        }
    }

    @And("Call selectMenu method with menu = {string}")
    public void callSelectMenuMethodWithMenu(String menu) {
        homePage.selectMenu(menu);
    }

    @Then("Verify the text {string}")
    public void verifyTheText(String expectedText) {

        String actualText = switch (expectedText) {
            case "Desktops" -> desktopsPage.getDesktopsText();
            case "Laptops & Notebooks" -> laptopsPage.getLaptopsAndNotebooksText();
            case "Components" -> componentsPage.getComponentsText();
            default -> throw new RuntimeException("Text not handled: " + expectedText);
        };

        Assert.assertEquals(actualText, expectedText, "Navigation text mismatch!");
    }
}
