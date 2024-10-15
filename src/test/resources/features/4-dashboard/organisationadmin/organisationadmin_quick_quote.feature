@quickquote @dashboard @organisation-admin
Feature:  As Organisation Admin, I should be able to generate Quick Quote

  @smoke-quickquote @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be able to generate Quick Quote successfully with Primary Applicant
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I click on Quick Quote button on Dashboard page
    And I should see Quick Quote page without any error
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    When I enter "<postcode>" and all required fields on Quick Quote form for Primary applicant
    And I select payment frequency "<frequency>" and click Calculate button
    And I wait for all quick quotes loading successfully
    Then I would get all quick quote results without any error
    And I should see quick quote results are sorted by ascending of Standard Policy price

  Examples:
    | user_role_name              | postcode | frequency | system_admin_acc |
    | Organisation Admin One      | SA1 8AZ  | Monthly   | System Admin     |
    | Organisation Admin Two      | ML11 8SR | Annually  | System Admin     |
    | Organisation Admin Three    | LL65 2TT | Monthly   | System Admin     |

  @smoke-quickquote @demo
  Scenario Outline: I'm "<user_role_name>" and I should be able to generate Quick Quote successfully with 1 Primary, 1 Partner and multiple Dependants Applicant
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I click on Quick Quote button on Dashboard page
    And I should see Quick Quote page without any error
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    When I enter "<postcode>" and all required fields on Quick Quote form for Primary with 1 Partner and <number_of_dependant> Dependants applicant
    And I select payment frequency "<frequency>" and click Calculate button
    And I wait for all quick quotes loading successfully
    Then I would get all quick quote results without any error
    And I should see quick quote results are sorted by ascending of Standard Policy price

    Examples:
      | user_role_name              | postcode | number_of_dependant | frequency | system_admin_acc |
      | Organisation Admin One      | EH22 5LN | 0                   | Monthly   | System Admin     |
      | Organisation Admin Two      | NP44 1QR | 1                   | Annually  | System Admin     |
      | Organisation Admin Three    | CF10 2HD | 2                   | Monthly   | System Admin     |

  @smoke-quickquote @demo
  Scenario Outline: I'm "<user_role_name>" and I should be able to generate Quick Quote successfully with 1 Primary and multiple Dependants Applicant
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I click on Quick Quote button on Dashboard page
    And I should see Quick Quote page without any error
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    When I enter "<postcode>" and all required fields on Quick Quote form for Primary with <number_of_dependant> Dependants without Partner applicant
    And I select payment frequency "<frequency>" and click Calculate button
    And I wait for all quick quotes loading successfully
    Then I would get all quick quote results without any error
    And I should see quick quote results are sorted by ascending of Standard Policy price

    Examples:
      | user_role_name              | postcode | number_of_dependant | frequency | system_admin_acc |
      | Organisation Admin One      | CF10 2HD | 1                   | Monthly   | System Admin     |
      | Organisation Admin Two      | LL65 2TT | 2                   | Annually  | System Admin     |
      | Organisation Admin Three    | CF37 1EQ | 3                   | Monthly   | System Admin     |