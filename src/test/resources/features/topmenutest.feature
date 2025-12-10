Feature: Top Menu Navigation

  @sanity
  Scenario: verifyUserShouldNavigateToDesktopsPageSuccessfully
    When Mouse hover on "Desktops" Tab and click
    And Call selectMenu method with menu = "Show All Desktops"
    Then Verify the text "Desktops"

  @sanity
  Scenario: verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully
    When Mouse hover on "Laptops & Notebooks" Tab and click
    And Call selectMenu method with menu = "Show All Laptops & Notebooks"
    Then Verify the text "Laptops & Notebooks"

  @sanity
  Scenario: verifyUserShouldNavigateToComponentsPageSuccessfully
    When Mouse hover on "Components" Tab and click
    And Call selectMenu method with menu = "Show All Components"
    Then Verify the text "Components"