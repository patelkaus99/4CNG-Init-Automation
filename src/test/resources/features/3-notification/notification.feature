@notification
Feature:  As user I should be able to verify in-app notification

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I able to verify in-app notification on Dashboard page
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Bell icon in header bar
    Then I should see in-app notification dropdown is displayed

    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |
      | Support Admin One           |
      | Support Admin Two           |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |
      | Sales Adviser One           |
      | Sales Adviser Two           |
      | Sales Adviser Three         |
      | Sales Adviser Four          |
      | Network Admin One           |
      | Network Admin Two           |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |
      | Underwriter One             |
      | Underwriter Two             |
      | Underwriter Three           |
      | Underwriter Four            |