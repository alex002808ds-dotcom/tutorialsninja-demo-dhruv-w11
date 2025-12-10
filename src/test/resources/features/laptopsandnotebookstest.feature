Feature: Laptops & Notebooks Verification

  @sanity
  Scenario: verifyProductsPriceDisplayHighToLowSuccessfully
    When Mouse hover on Laptops & Notebooks Tab and click
    And Click on "Show All Laptops & Notebooks"
    And Select Sort By "Price (High > Low)"
    Then Verify the Product price is arranged from High to Low

  @smoke @regression
  Scenario: verifyThatUserPlaceOrderSuccessfully
    When Mouse hover on Laptops & Notebooks Tab and click
    And Click on "Show All Laptops & Notebooks"
    And Select Sort By "Price (High > Low)"
    And Select Product "MacBook"
    Then Verify the text "MacBook"
    When Click on "Add To Cart" button
    Then Verify the message "Success: You have added MacBook to your shopping cart!"
    And Click on link "shopping cart" in success message
    Then Verify the text "Shopping Cart"
    And Verify the Product name "MacBook"
    When Change Quantity "2"
    And Click on "Update" button
    Then Verify the message "Success: You have modified your shopping cart!"
    And Verify the Total "£737.45"
    When Click on "Checkout" button
    Then Verify the text "Checkout"
    And Verify the text "New Customer"
    When Click on "Guest Checkout" radio button
    And Click on "Continue" button
    And Fill the mandatory fields
    And Click on "Continue" button
    And Add comments about your order
    And Check the Terms & Conditions checkbox
    And Click on "Continue" button
    Then Verify the message "Warning: Payment method required!"
