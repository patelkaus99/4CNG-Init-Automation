@regression-client-journey @regression-vitality
Feature: As Organisation Admin Or Sales Adviser, I should be able to create client journey

  Background:
    Given I am on the Login page
    And I select a credential with Organisation Admin Two to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I should see Dashboard page with correct dashboard heading Organisation dashboard is displayed

  @regression @regression-vitality @regression-new @regression-mori @regression-new-mori-vitality
  Scenario Outline: [Regression] I create a New PMI MORI - VitalityHealth Journey - product Personal Health Care
    Given I begin a new journey with "<journey_data_file>" "<underwriting_style>" "<underwriting_type>" "<provider>" "<product>" "<current_policy>"
    Given I click on Create New Lead button on Dashboard page
    And I should see Add Lead page without any error
    When I enter all required fields on Add Lead page with lead info for client journey
    And I click on Create Lead button
    Then I verify Lead successfully added text message
    And I click on meat ball icon at the end of created lead info 's row
    And I click on Start Journey button on flyout panel
    When I select Private Medical Insurance type and click Yes button on Commence Journey popup display
    Then I verify Client journey started successfully text message
    And I get Reference ID of the journey

    Then I should see Consent page and all elements displayed without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page and all elements displayed without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page and all elements displayed without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page and all elements displayed without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page and all elements displayed without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page and all elements displayed without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page and all elements displayed without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page and all elements displayed without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    Then I should see Start Date & Budget page and all elements displayed without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page and all elements displayed without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>" and see all quote details successfully
    And I select all available quotes on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I copy "<provider>" "<product>" quote successfully and delete the copied quote successfully
    And I click on View Brochure of "<product>" quotation then see and download brochure successfully
    And I click on View Demands & needs of "<product>" quotation then see and download Demands & needs documents successfully
    And I click on Push To Portal of all quotation and see success message without any error

    # Logout, go to mailtrap, check the mail sent to client and activate client account:
    Then I logout successfully
    When I open Mailtrap in new tab and login
    Then I should see Email Testing Inboxes page is displayed
    And I select the first New portal registration email sent to primary applicant email
    Then I should see Activate user page without any error
    And I enter password and confirm to activate user

    # Login to client portal to check all pushed quotes:
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Quotes button on Dashboard page
    Then I should see Client portal Quotes page without any error
    And I should see all pushed quotes displayed without any error
    And I verify each quote details
    And I view and download all documents of each quote successfully
    And I view and download Brochure of each quote successfully
    Then I logout and close client portal tab
    Then I close mailtrap tab
    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Onboard button
    And I click on Submit application button
    Then I should be redirected to the VitalityHealth portal
    And I back to Onboard Policy tab
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

    # Go to client portal to check policy details:
    When I open Client portal in new tab
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Policies button on Dashboard page
    Then I should see Client portal Policies page without any error
    And I should see onboarded policy displayed without any error
    And I verify onboarded policy details
    And I view and download all documents of onboarded policy successfully
    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                                  | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc | provider_admin_acc     |
      | vitality/regression/journey_regression_ID68_New_Vitality_MORI.json | New                | MORI              | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |
      | vitality/regression/journey_regression_ID69_New_Vitality_MORI.json | New                | MORI              | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |
      | vitality/regression/journey_regression_ID70_New_Vitality_MORI.json | New                | MORI              | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |

  @regression @regression-vitality @regression-new @regression-fmu @regression-new-fmu-vitality
  Scenario Outline: [Regression] I create a New PMI FMU - VitalityHealth Journey - product Personal Health Care
    Given I begin a new journey with "<journey_data_file>" "<underwriting_style>" "<underwriting_type>" "<provider>" "<product>" "<current_policy>"
    Given I click on Create New Lead button on Dashboard page
    And I should see Add Lead page without any error
    When I enter all required fields on Add Lead page with lead info for client journey
    And I click on Create Lead button
    Then I verify Lead successfully added text message
    And I click on meat ball icon at the end of created lead info 's row
    And I click on Start Journey button on flyout panel
    When I select Private Medical Insurance type and click Yes button on Commence Journey popup display
    Then I verify Client journey started successfully text message
    And I get Reference ID of the journey

    Then I should see Consent page and all elements displayed without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page and all elements displayed without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page and all elements displayed without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page and all elements displayed without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page and all elements displayed without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page and all elements displayed without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page and all elements displayed without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page and all elements displayed without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    Then I should see Start Date & Budget page and all elements displayed without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page and all elements displayed without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>" and see all quote details successfully
    And I select all available quotes on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I copy "<provider>" "<product>" quote successfully and delete the copied quote successfully
    And I click on View Brochure of "<product>" quotation then see and download brochure successfully
    And I click on View Demands & needs of "<product>" quotation then see and download Demands & needs documents successfully
    And I click on Push To Portal of all quotation and see success message without any error

    # Logout, go to mailtrap, check the mail sent to client and activate client account:
    Then I logout successfully
    When I open Mailtrap in new tab and login
    Then I should see Email Testing Inboxes page is displayed
    And I select the first New portal registration email sent to primary applicant email
    Then I should see Activate user page without any error
    And I enter password and confirm to activate user

    # Login to client portal to check all pushed quotes:
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Quotes button on Dashboard page
    Then I should see Client portal Quotes page without any error
    And I should see all pushed quotes displayed without any error
    And I verify each quote details
    And I view and download all documents of each quote successfully
    And I view and download Brochure of each quote successfully
    Then I logout and close client portal tab
    Then I close mailtrap tab
    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Onboard button
    And I click on Submit application button
    Then I should be redirected to the VitalityHealth portal
    And I back to Onboard Policy tab
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

    # Go to client portal to check policy details:
    When I open Client portal in new tab
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Policies button on Dashboard page
    Then I should see Client portal Policies page without any error
    And I should see onboarded policy displayed without any error
    And I verify onboarded policy details
    And I view and download all documents of onboarded policy successfully
    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                                       | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc | provider_admin_acc     |
      | vitality/regression/journey_regression_ID71_New_Vitality_FMU.json       | New                | FMU               | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |
      | vitality/regression/journey_regression_ID72_New_Vitality_FMU.json       | New                | FMU               | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |
      | vitality/regression/journey_regression_ID73_New_Vitality_FMU.json       | New                | FMU               | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |
      | vitality/regression/journey_regression_ID74_New_Vitality_ChildOnly.json | New                | FMU               | VitalityHealth | Personal Health Care | No             | System Admin     | vitalityProvider Admin |

  @regression @regression-vitality @regression-switch @regression-fmu @regression-switch-fmu-vitality
  Scenario Outline: [Regression] I create a Switch PMI FMU - VitalityHealth Journey - product Personal Health Care
    Given I begin a new journey with "<journey_data_file>" "<underwriting_style>" "<underwriting_type>" "<provider>" "<product>" "<current_policy>"
    Given I click on Create New Lead button on Dashboard page
    And I should see Add Lead page without any error
    When I enter all required fields on Add Lead page with lead info for client journey
    And I click on Create Lead button
    Then I verify Lead successfully added text message
    And I click on meat ball icon at the end of created lead info 's row
    And I click on Start Journey button on flyout panel
    When I select Private Medical Insurance type and click Yes button on Commence Journey popup display
    Then I verify Client journey started successfully text message
    And I get Reference ID of the journey

    Then I should see Consent page and all elements displayed without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page and all elements displayed without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page and all elements displayed without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page and all elements displayed without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page and all elements displayed without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page and all elements displayed without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page and all elements displayed without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page and all elements displayed without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    And I click on Save and Continue button on Switch Declarations modal
    Then I should see Start Date & Budget page and all elements displayed without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page and all elements displayed without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>" and see all quote details successfully
    And I select all available quotes on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I copy "<provider>" "<product>" quote successfully and delete the copied quote successfully
    And I click on View Brochure of "<product>" quotation then see and download brochure successfully
    And I click on View Demands & needs of "<product>" quotation then see and download Demands & needs documents successfully
    And I click on Push To Portal of all quotation and see success message without any error

    # Logout, go to mailtrap, check the mail sent to client and activate client account:
    Then I logout successfully
    When I open Mailtrap in new tab and login
    Then I should see Email Testing Inboxes page is displayed
    And I select the first New portal registration email sent to primary applicant email
    Then I should see Activate user page without any error
    And I enter password and confirm to activate user

    # Login to client portal to check all pushed quotes:
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Quotes button on Dashboard page
    Then I should see Client portal Quotes page without any error
    And I should see all pushed quotes displayed without any error
    And I verify each quote details
    And I view and download all documents of each quote successfully
    And I view and download Brochure of each quote successfully
    Then I logout and close client portal tab
    Then I close mailtrap tab
    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Onboard button
    And I click on Submit application button
    Then I should be redirected to the VitalityHealth portal
    And I back to Onboard Policy tab
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

    # Go to client portal to check policy details:
    When I open Client portal in new tab
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Policies button on Dashboard page
    Then I should see Client portal Policies page without any error
    And I should see onboarded policy displayed without any error
    And I verify onboarded policy details
    And I view and download all documents of onboarded policy successfully
    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                                    | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc | provider_admin_acc     |
      | vitality/regression/journey_regression_ID75_Switch_Vitality_FMU.json | Switch             | FMU               | VitalityHealth | Personal Health Care | Yes            | System Admin     | vitalityProvider Admin |

  @regression @regression-vitality @regression-switch @regression-mori @regression-switch-mori-vitality
  Scenario Outline: [Regression] I create a Switch PMI MORI - VitalityHealth Journey - product Personal Health Care
    Given I begin a new journey with "<journey_data_file>" "<underwriting_style>" "<underwriting_type>" "<provider>" "<product>" "<current_policy>"
    Given I click on Create New Lead button on Dashboard page
    And I should see Add Lead page without any error
    When I enter all required fields on Add Lead page with lead info for client journey
    And I click on Create Lead button
    Then I verify Lead successfully added text message
    And I click on meat ball icon at the end of created lead info 's row
    And I click on Start Journey button on flyout panel
    When I select Private Medical Insurance type and click Yes button on Commence Journey popup display
    Then I verify Client journey started successfully text message
    And I get Reference ID of the journey

    Then I should see Consent page and all elements displayed without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page and all elements displayed without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page and all elements displayed without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page and all elements displayed without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page and all elements displayed without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page and all elements displayed without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page and all elements displayed without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page and all elements displayed without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    And I click on Save and Continue button on Switch Declarations modal
    Then I should see Start Date & Budget page and all elements displayed without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page and all elements displayed without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>" and see all quote details successfully
    And I select all available quotes on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I copy "<provider>" "<product>" quote successfully and delete the copied quote successfully
    And I click on View Brochure of "<product>" quotation then see and download brochure successfully
    And I click on View Demands & needs of "<product>" quotation then see and download Demands & needs documents successfully
    And I click on Push To Portal of all quotation and see success message without any error

    # Logout, go to mailtrap, check the mail sent to client and activate client account:
    Then I logout successfully
    When I open Mailtrap in new tab and login
    Then I should see Email Testing Inboxes page is displayed
    And I select the first New portal registration email sent to primary applicant email
    Then I should see Activate user page without any error
    And I enter password and confirm to activate user

    # Login to client portal to check all pushed quotes:
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Quotes button on Dashboard page
    Then I should see Client portal Quotes page without any error
    And I should see all pushed quotes displayed without any error
    And I verify each quote details
    And I view and download all documents of each quote successfully
    And I view and download Brochure of each quote successfully
    Then I logout and close client portal tab
    Then I close mailtrap tab
    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Onboard button
    And I click on Submit application button
    Then I should be redirected to the VitalityHealth portal
    And I back to Onboard Policy tab
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

    # Go to client portal to check policy details:
    When I open Client portal in new tab
    Then I should see Client portal Login page without any error
    And I login with activated account successfully
    Then I should see Client portal Dashboard page without any error
    When I click on Policies button on Dashboard page
    Then I should see Client portal Policies page without any error
    And I should see onboarded policy displayed without any error
    And I verify onboarded policy details
    And I view and download all documents of onboarded policy successfully
    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                                     | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc | provider_admin_acc     |
      | vitality/regression/journey_regression_ID76_Switch_Vitality_MORI.json | Switch             | MORI              | VitalityHealth | Personal Health Care | Yes            | System Admin     | vitalityProvider Admin |
