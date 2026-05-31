Feature: Bikeleasing portal registration
  As a new Bikeleasing portal user
  I want to register with my employer code and personal data
  So that I can receive access to the Bikeleasing portal

  Background:
    Given the Bikeleasing portal is available
    And the cookie banner does not block the registration form
    And the user is on the registration page
    And the user switches the portal language to English

  Scenario: Successful registration with valid data
    Given valid registration data has been generated
    When the user completes the registration form using the generated registration data
    And the user clicks the "Register" button
    Then a registration email should be sent to the generated email address
    And the registration email should contain a User ID in the expected format

  Scenario: Validation error for invalid employer code
    When the user enters "ZZ99" into the "Company Code" field
    Then an error message for the "Company Code" field should be displayed

  Scenario Outline: Required fields are validated before registration can be submitted
    Given valid registration data has been generated
    And the user has filled in all required registration fields
    When the user clears the generated "<field>" value
    Then a required field validation message should be displayed for "<field>"
    And the user clicks the "Register" button
    And the popup with "<error>" should be displayed for the empty required "<field>" field

    Examples:
      | field                                           | error                                                       |
      | Company Code                                    | Company Code is required                                    |
      | Salutation                                      | Salutation is required                                      |
      | First Name                                      | First Name is required                                      |
      | Last Name                                       | Last Name is required                                       |
      | Email                                           | Email is required                                           |
      | Phone                                           | Phone is required                                           |
      | Personnel Number / Valuenet ID (0 if Unknown)   | Personnel Number / Valuenet ID (0 if Unknown) is required   |
      | Password                                        | Password is required                                        |

  Scenario Outline: Invalid email addresses are rejected
    Given valid registration data has been generated
    And the user has filled in all required registration fields
    When the user replaces the generated email with "<email>"
    And the user clicks the "Register" button
    Then an email format validation message should be displayed

    Examples:
      | email             |
      | test.user         |
      | test.user@        |
      | test.user@invalid |

  Scenario: Privacy policy notice is visible before registration
    Then the registration form should display the privacy policy notice
    And the notice should contain a link to the "Privacy policy"
    When the user clicks the "Privacy policy" link in the privacy policy notice
    Then the privacy policy should be opened in a new browser tab

  Scenario: User returns from registration to the login page
    When the user clicks the "Back" button
    Then the login page should be opened