Feature: Login Page Validation

  @login1
  Scenario: Customer account login
    Given Kapruka is launched
    When user enters email and password
    Then login should be successfully