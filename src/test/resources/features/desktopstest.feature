Feature: Desktop Product Verification

  @sanity
  Scenario: verifyProductArrangeInAlphabeticalOrder
    When Mouse hover on Desktops Tab and click
    And Select Sort By position "Name: Z to A"
    Then Verify the products are arranged in Descending order

  @smoke @regression
  Scenario Outline: verifyProductAddedToShoppingCartSuccessfully
    When Mouse hover on Currency Dropdown and click
    And Mouse hover on "£Pound Sterling" and click
    And Mouse hover on Desktops Tab and click
    And Select Sort By position "Name: A to Z"
    And Select product "<product>"
    Then Verify the Text "<product>"
    When Enter Qty "1"
    And Click on "Add to Cart" button
    Then Verify the Message "Success: You have added <product> to your shopping cart!"
    And Click on link "shopping cart" in success message
    Then Verify the text "Shopping Cart"
    And Verify the Product name "<product>"
    And Verify the Model "<model>"
    And Verify the Total "<price>"

    Examples:
      | product        | model      | price   |
      | HTC Touch HD   | Product 1  | £74.73 |
      | iPhone         | Product 11 | £75.46 |
      | iPod Classic   | Product 20 | £74.73 |
      | MacBook        | Product 16 | £368.73|
      | MacBook Air    | Product 17 | £736.23|
      | Sony VAIO      | Product 19 | £736.23|
