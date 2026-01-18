Feature: Login Functionality

  Background: opening page
    Given user is in the login page

  Scenario: Valid user should Login to the Upright Forum application
    When user enters username
    And user enters password
    And user click on Login Button
    Then verify that user should be redirected to the profile page

  @smoke
  Scenario Outline: Valid user should Login to the Upright Forum application
    When user enters valid or invalid <username> and <password>
    And user click on Login Button
    Then verify that user receive an error <expectedMessage>
    Examples:
      | username    | password   | expectedMessage                                  |  |
      | "TestUser"  | "Test@456" | "Incorrect password, please try again"           |  |
      | "TestUser1" | "Test@123" | "Incorrect username, please try again"                |  |
      | "TestUser1" | "Test@456" | "Invalid username or password, please try again" |  |