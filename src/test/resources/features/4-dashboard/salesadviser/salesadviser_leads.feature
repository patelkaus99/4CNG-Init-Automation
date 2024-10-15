@leads @dashboard @sales-adviser
Feature:  As Sales Adviser, I should be able to verify Leads on dashboard

  @smoke @demo
 Scenario Outline: I'm "<user_role_name>" and I should be able to Create new Lead successfully after enter all Mandatory Details
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    And I click on Create New Lead button on Dashboard page
    And I should see Add Lead page without any error
    When I enter all required fields on Add Lead page with current timestamp
    And I click on Create Lead button
    Then I verify Lead successfully added text message
    Then I verify created lead account is displayed on Manage Lead page with correct email
    Examples:
      | user_role_name              |
      | Sales Adviser One           |
      | Sales Adviser Two           |
      | Sales Adviser Three         |
      | Sales Adviser Four          |