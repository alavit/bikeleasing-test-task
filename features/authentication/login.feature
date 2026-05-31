Feature: Bikeleasing portal login
  As a registered Bikeleasing portal user
  I want to sign in with my Bikeleasing user ID and password
  So that I can access my personal portal area

  Background:
    Given the Bikeleasing portal is available
    And the cookie banner does not block the login form
    And the user is on the login page
    And the user switches the portal language to English

  Scenario: Successful login with valid credentials
    Given the user has a valid Bikeleasing account
    When the user enters "A1B2-C3D4" into the "User ID" field
    And the user enters a valid password into the "Password" field
    And the user clicks the "Log in" button
    Then the user should be redirected to the portal area available for their role

  Scenario Outline: Login is not possible while required credentials are missing
    When the user enters "<bikeleasingUserId>" into the "User ID" field
    And the user enters "<password>" into the "Password" field
    Then the "Log in" button should be disabled

    Examples:
      | bikeleasingUserId | password      |
      |                   | ValidPass123! |
      | A1B2-C3D4         |               |
      |                   |               |

  Scenario Outline: Invalid credentials are rejected
    When the user enters "<bikeleasingUserId>" into the "User ID" field
    And the user enters "<password>" into the "Password" field
    And the user clicks the "Log in" button
    Then a login error message should be displayed
    And the user should remain on the login page

    Examples:
      | bikeleasingUserId | password        |
      | A1B2-C3D4         | WrongPass123!   |
      | Z9Y8-X7W6         | UnknownPass123! |

  Scenario: User navigates to password recovery
    When the user clicks the "Password forgotten?" link
    Then the password recovery page should be opened
    And the "User ID" field should be visible

  Scenario: User navigates from login to registration
    When the user clicks the "Register now" link
    Then the registration page should be opened
    And the "Company Code" field should be visible

  Scenario: User continues as guest
    When the user clicks the "Continue as guest" link
    Then the guest area should be opened
    And the user should not be authenticated as a registered portal user