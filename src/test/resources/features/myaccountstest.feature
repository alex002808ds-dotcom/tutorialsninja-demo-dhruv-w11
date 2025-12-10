Feature: My Account Functionality

  @sanity
  Scenario: verifyUserShouldNavigateToRegisterPageSuccessfully
    When Click on My Account Link
    And Call selectMyAccountOptions method with "Register"
    Then Verify the text "Register Account"

  @sanity
  Scenario: verifyUserShouldNavigateToLoginPageSuccessfully
    When Click on My Account Link
    And Call selectMyAccountOptions method with "Login"
    Then Verify the text "Returning Customer"

  @regression
  Scenario: verifyThatUserRegisterAccountSuccessfully
    When Click on My Account Link
    And Call selectMyAccountOptions method with "Register"
    And Enter First Name
    And Enter Last Name
    And Enter Email
    And Enter Telephone
    And Enter Password
    And Enter Password Confirm
    And Select Subscribe Yes radio button
    And Click on Privacy Policy checkbox
    And Click on Continue button
    Then Verify the message "Your Account Has Been Created!"
    When Click on Continue button
    And Click on My Account Link
    And Call selectMyAccountOptions method with "Logout"
    Then Verify the text "Account Logout"
    And Click on Continue button

  @smoke @regression
  Scenario: verifyThatUserShouldLoginAndLogoutSuccessfully
    When Click on My Account Link
    And Call selectMyAccountOptions method with "Login"
    And Enter Email address
    And Enter Password
    And Click on Login button
    Then Verify the text "My Account"
    When Click on My Account Link
    And Call selectMyAccountOptions method with "Logout"
    Then Verify the text "Account Logout"
    And Click on Continue button