@registration
Feature:  As user I should be able to verify registration page

  @smoke @demo
  Scenario:  I should be navigate to Register page without any Error
    When I am on the Registration page
    Then I should see Register Company Details page without any error

  @smoke @demo
  Scenario: I should be navigate to Login page without any error
    When I am on the Registration page
    And I click on Back To Login button
    Then I should see Login page without any error

  @smoke @demo
  Scenario Outline: I should be navigate to Contact Detail after completed and submitted Company Details form
    When I am on the Registration page
    And I enter Company Name with value "<company_name>"
    And I enter Company Number with value "<company_number>"
    And I enter FCA Reference with value <fca_reference>
    And I enter Website with value "<website_url>"
    And I click on Next button to navigate to Register Contact Detail page
    Then I should see Register Contact Details page without any error

    Examples:
    | company_name    | company_number   | fca_reference | website_url         |
    | TestCompany     | TestNumber       | 123456        | www.testwebsite.com |

  @smoke @demo
  Scenario: I should be able to enter Postcode and search auto address
    Given I am on the Registration page
    And I enter all required fields on Company Details page and click on Next button
    And I enter all required fields on Contact Details page and click on Next button
    When I enter Postcode with value "DH6 1AH"
    And I click on Search button next to postcode textbox
    Then I should see an Address dropdown list
    When I select first address in address dropdown list
    Then I should see all fields to populate address details without any error


  @smoke @demo
  Scenario: I should be able to enter Postcode and enter manually address
    Given I am on the Registration page
    And I enter all required fields on Company Details page and click on Next button
    And I enter all required fields on Contact Details page and click on Next button
    When I enter Postcode with value "DH6 1AH"
    And I click on Enter manually button next to postcode textbox
    Then I should see all fields to populate address details without any error

  @smoke @demo
  Scenario: I should be navigate to Submit page after completed and submitted all Contact Details
    Given I am on the Registration page
    When I enter all required fields on Company Details page and click on Next button
    And I enter all required fields on Contact Details page and click on Next button
    And I enter all required field on Company Address page and click on Next button
    Then I should see Register Submit page without any error

  @smoke @demo
  Scenario: I should be able to tick the checkbox for Consent for Privacy policy and Terms & Conditions
    Given I am on the Registration page
    When I enter all required fields on Company Details page and click on Next button
    And I enter all required fields on Contact Details page and click on Next button
    And I enter all required field on Company Address page and click on Next button
    Then I should able to tick Privacy policy and Terms & Conditions checkboxes

  @smoke @demo
  Scenario: I should able to Register New Organisation Successfully
    Given I am on the Registration page
    When I enter all required fields on Company Details page and click on Next button
    And I enter all required fields on Contact Details page and click on Next button
    And I enter all required field on Company Address page and click on Next button
    And I tick Privacy policy and Terms & Conditions checkboxes on Register Submit page and click on Submit button
    Then I verify User registration successful text message
    And I should see Thank you for registering page
    When I am on the Login page
    And I login with credential System Admin successfully
    And I click on Manage Organisations button on Dashboard page
    Then I should see Manage Organisations page without any error
    And I click on meat ball icon at the row of newly created Organisation account
    And I approve and activate Organisation account