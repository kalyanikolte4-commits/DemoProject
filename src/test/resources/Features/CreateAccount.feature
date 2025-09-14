Feature: Create Account option Validation

  @create_account

  Scenario: Create new user account
    Given URL is launched
    When user clicks on create new account link
    Then user should be navigated to create account page