Feature: To validate the login

  Background:  I launch the URL

    @smoke
  Scenario: Check weather user is able to open the application
    Then I land on the login page
    # This is the comment in cucumber

  @Login
  Scenario Outline: Verify if the user logs in with Valid Credentials
    When I land on the login page
    Then I enter the email as <email>
    Then I enter the password as <password>

    Examples:
      | email            |   password |
      | john@yopmail.com |   password |
      | john@yeda.com    |   pass     |

  @Login
  Scenario: Verify the user is able to land on loans tab
    When I land on the login page
    And  I click on the Loans tab
    Then I should be on loans tab