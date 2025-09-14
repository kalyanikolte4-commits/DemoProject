Feature: Select dropdown options
@SelectDropdown
  Scenario: Select dropdown option by visible text
    Given URL is launched
    When User selects dropdown option from "INR" option
    Then Select second option from dropdown
