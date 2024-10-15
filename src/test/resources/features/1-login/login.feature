@login
Feature:  As user I should be able to login with valid credentials

  @smoke @demo
  Scenario Outline:  I able to login as "<user_role_name>" and Navigate to <dashboard_heading>
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    When I login with valid credential successfully
    Then I should see Dashboard page with correct dashboard heading "<dashboard_heading>" is displayed

    Examples:
      | user_role_name              | dashboard_heading       |
      | System Admin One            | Admin dashboard         |
      | Support Admin One           | Admin dashboard         |
      | Organisation Admin One      | Organisation dashboard  |
      | Organisation Admin Two      | Organisation dashboard  |
      | Organisation Admin Three    | Organisation dashboard  |
      | Sales Adviser One           | Organisation dashboard  |
      | Sales Adviser Two           | Organisation dashboard  |
      | Sales Adviser Three         | Organisation dashboard  |
      | Network Admin One           | Network dashboard       |
      | Network Admin Two           | Network dashboard       |
      | Network Member AdminOne     | Network dashboard       |
      | Provider Admin One          | Provider dashboard      |
      | Provider Admin Two          | Provider dashboard      |
      | Underwriter One             | Provider dashboard      |
      | Underwriter Two             | Provider dashboard      |
#      | System Admin                | Admin dashboard         |
#      | System Admin Two            | Admin dashboard         |
#      | Support Admin Two           | Admin dashboard         |
#      | Sales Adviser Four          | Organisation dashboard  |
#      | Network Member AdminTwo     | Network dashboard       |
#      | Network Member AdminThree   | Network dashboard       |
#      | Provider Admin Three        | Provider dashboard      |
#      | Underwriter Three           | Provider dashboard      |
#      | Underwriter Four            | Provider dashboard      |