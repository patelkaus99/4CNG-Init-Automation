@regression-client-journey
Feature:  As Organisation Admin Or Sales Adviser, I should be able to create client journey

  Background:
    Given I am on the Login page
    And I select a credential with Organisation Admin Two to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I should see Dashboard page with correct dashboard heading Organisation dashboard is displayed

  @regression @regression-aviva @regression-new @regression-fmu @regression-new-fmu-aviva
  Scenario Outline: [Regression] I create a New PMI FMU - Aviva Journey - product Healthier Solutions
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
#
#    # Logout, go to mailtrap, check the mail sent to client and activate client account:
#    Then I logout successfully
#    When I open Mailtrap in new tab and login
#    Then I should see Email Testing Inboxes page is displayed
#    And I select the first New portal registration email sent to primary applicant email
#    Then I should see Activate user page without any error
#    And I enter password and confirm to activate user

#    # Login to client portal to check all pushed quotes:
#    Then I should see Client portal Login page without any error
#    And I login with activated account successfully
#    Then I should see Client portal Dashboard page without any error
#    When I click on Quotes button on Dashboard page
#    Then I should see Client portal Quotes page without any error
#    And I should see all pushed quotes displayed without any error
#    And I verify each quote details
##    And I view and download all documents of each quote successfully
##    And I view and download Brochure of each quote successfully
#    Then I logout and close client portal tab
#    Then I close mailtrap tab
#    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation then see and download Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Aviva PMI policy within the past year page without any error
    And I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?
    And I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months
    And I click on Save and Continue button
    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Aviva Health Declaration page and all elements displayed without any error
    And I click on Yes button to question Client confirm understand health declaration?
    And I click on Save and Continue button
    Then I should see Payment setup page and all elements displayed without any error
    And I answer question Will use personal account to pay policy?
    And I verify elements and enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page and all elements displayed without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page and all elements displayed without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page then see and download Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout then see and download Application form documents successfully

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

#    # Go to client portal to check policy details:
#    When I open Client portal in new tab
#    Then I should see Client portal Login page without any error
#    And I login with activated account successfully
#    Then I should see Client portal Dashboard page without any error
#    When I click on Policies button on Dashboard page
#    Then I should see Client portal Policies page without any error
#    And I should see onboarded policy displayed without any error
#    And I verify onboarded policy details
#    And I view and download all documents of onboarded policy successfully
#    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                                 | underwriting_style | underwriting_type | provider | product             | current_policy | system_admin_acc | provider_admin_acc |
      | aviva/regression/journey_regression_ID5_New_Aviva_FMU.json        | New                | FMU               | Aviva    | Healthier Solutions | No             | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID6_New_Aviva_FMU.json        | New                | FMU               | Aviva    | Healthier Solutions | No            | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID7_New_Aviva_FMU.json        | New                | FMU               | Aviva    | Healthier Solutions | No             | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID11_New_Aviva_ChildOnly.json | New                | FMU               | Aviva    | Healthier Solutions | No             | System Admin     | Provider Admin One |

  @regression @regression-aviva @regression-new @regression-mori @regression-new-mori-aviva
  Scenario Outline: [Regression] I create a New PMI MORI - Aviva Journey - product Healthier Solutions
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

#    # Logout, go to mailtrap, check the mail sent to client and activate client account:
#    Then I logout successfully
#    When I open Mailtrap in new tab and login
#    Then I should see Email Testing Inboxes page is displayed
#    And I select the first New portal registration email sent to primary applicant email
#    Then I should see Activate user page without any error
#    And I enter password and confirm to activate user
#
#    # Login to client portal to check all pushed quotes:
#    Then I should see Client portal Login page without any error
#    And I login with activated account successfully
#    Then I should see Client portal Dashboard page without any error
#    When I click on Quotes button on Dashboard page
#    Then I should see Client portal Quotes page without any error
#    And I should see all pushed quotes displayed without any error
#    And I verify each quote details
##    And I view and download all documents of each quote successfully
##    And I view and download Brochure of each quote successfully
#    Then I logout and close client portal tab
#    Then I close mailtrap tab
#    And I back to 4c platform - Client journey tab

    #Back to client journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    # Continue journey:
    Then I should see Quotation summary page without any error
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation then see and download Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Aviva PMI policy within the past year page without any error
    And I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?
    And I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months
    And I click on Save and Continue button
    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Payment setup page and all elements displayed without any error
    And I answer question Will use personal account to pay policy?
    And I verify elements and enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page and all elements displayed without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page and all elements displayed without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page then see and download Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout then see and download Application form documents successfully

    # Awaiting acceptance:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    And I click on meat ball icon at the row of Policy of client in Awaiting Acceptance table
    And I click on Accept or Decline button to accept or decline policy successfully
    Then I logout successfully

#    # Go to client portal to check policy details:
#    When I open Client portal in new tab
#    Then I should see Client portal Login page without any error
#    And I login with activated account successfully
#    Then I should see Client portal Dashboard page without any error
#    When I click on Policies button on Dashboard page
#    Then I should see Client portal Policies page without any error
#    And I should see onboarded policy displayed without any error
#    And I verify onboarded policy details
#    And I view and download all documents of onboarded policy successfully
#    And I view and download Demands & Needs of onboarded policy successfully

    Examples:
      | journey_data_file                                            | underwriting_style | underwriting_type | provider | product             | current_policy | system_admin_acc | provider_admin_acc |
      | aviva/regression/journey_regression_ID8_New_Aviva_MORI.json  | New                | MORI              | Aviva    | Healthier Solutions | No             | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID9_New_Aviva_MORI.json  | New                | MORI              | Aviva    | Healthier Solutions | No             | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID10_New_Aviva_MORI.json | New                | MORI              | Aviva    | Healthier Solutions | No            | System Admin     | Provider Admin One |

  @regression @regression-aviva @regression-switch @regression-fmu @regression-switch-fmu-aviva
  Scenario Outline: [Regression] I create a Switch PMI FMU - Aviva Journey - product Healthier Solutions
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
#    And I view and download all documents of each quote successfully
#    And I view and download Brochure of each quote successfully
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
    And I click on Application form of selected quotation then see and download Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Aviva PMI policy within the past year page without any error
    And I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?
    And I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months
    And I click on Save and Continue button
    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Request certificate of Insurance page and all elements displayed without any error
    And I upload Previous Medical Certificate file on Request certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Start application form page and all elements displayed without any error
    And I click on Yes button to question Complete application online?
    And I click on Save and Continue button
    Then I should see Aviva Switch disclosures page without any error
    And I answer all questions on Aviva Switch disclosures page and verify the answer displayed without any error
    And I click on Save and Continue button
    Then I should see Aviva Switch declaration confirmation page and all elements displayed without any error
    And I click on Yes button to all Consent questions on Aviva Switch declaration confirmation page
    And I click on Save and Continue button
    Then I should see Submit to provider page and all elements displayed without any error
    And I click on Submit policy to provider button
    # Accept policy:
    Then I logout and login with provider "<provider_admin_acc>" to assess quote
    And I logout successfully
    # Back to journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    Then I should see Submit to provider page and all elements displayed without any error
    And I verify underwriting status details after submit to provider
    And I click on Save and Continue button
    Then I should see Payment setup page and all elements displayed without any error
    And I answer question Will use personal account to pay policy?
    And I verify elements and enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page and all elements displayed without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page and all elements displayed without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Demand certificate of Insurance page and all elements displayed without any error
    And I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page then see and download Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout then see and download Application form documents successfully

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
      | journey_data_file                                                    | underwriting_style | underwriting_type | provider | product             | current_policy | system_admin_acc | provider_admin_acc |
      | aviva/regression/journey_regression_ID12_Switch_Aviva_FMU.json       | Switch             | FMU               | Aviva    | Healthier Solutions | Yes            | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID14_Switch_Aviva_ChildOnly.json | Switch             | FMU               | Aviva    | Healthier Solutions | Yes            | System Admin     | Provider Admin One |

  @regression @regression-aviva @regression-switch @regression-mori @regression-switch-mori-aviva
  Scenario Outline: [Regression] I create a Switch PMI MORI - Aviva Journey - product Healthier Solutions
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
#    And I view and download all documents of each quote successfully
#    And I view and download Brochure of each quote successfully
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
    And I click on Application form of selected quotation then see and download Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Aviva PMI policy within the past year page without any error
    And I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?
    And I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months
    And I click on Save and Continue button
    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Request certificate of Insurance page and all elements displayed without any error
    And I upload Previous Medical Certificate file on Request certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Start application form page and all elements displayed without any error
    And I click on Yes button to question Complete application online?
    And I click on Save and Continue button
    Then I should see Aviva Switch disclosures page without any error
    And I answer all questions on Aviva Switch disclosures page and verify the answer displayed without any error
    And I click on Save and Continue button
    Then I should see Aviva Switch declaration confirmation page and all elements displayed without any error
    And I click on Yes button to all Consent questions on Aviva Switch declaration confirmation page
    And I click on Save and Continue button
    Then I should see Submit to provider page and all elements displayed without any error
    And I click on Submit policy to provider button
    # Accept policy:
    Then I logout and login with provider "<provider_admin_acc>" to assess quote
    And I logout successfully
    # Back to journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    Then I should see Submit to provider page and all elements displayed without any error
    And I verify underwriting status details after submit to provider
    And I click on Save and Continue button
    Then I should see Payment setup page and all elements displayed without any error
    And I answer question Will use personal account to pay policy?
    And I verify elements and enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page and all elements displayed without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page and all elements displayed without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Demand certificate of Insurance page and all elements displayed without any error
    And I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page then see and download Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout then see and download Application form documents successfully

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
      | journey_data_file                                               | underwriting_style | underwriting_type | provider | product             | current_policy | system_admin_acc | provider_admin_acc |
      | aviva/regression/journey_regression_ID13_Switch_Aviva_MORI.json | Switch             | MORI              | Aviva    | Healthier Solutions | Yes            | System Admin     | Provider Admin One |
      | aviva/regression/journey_regression_ID14A_Switch_Aviva_MORI.json| Switch             | MORI              | Aviva    | Healthier Solutions | Yes            | System Admin     | Provider Admin One |

  @regression @regression-aviva @regression-switch @regression-aviva-no-online-application-form
  Scenario Outline: [Regression] I create a Switch PMI - Aviva Journey - No online application form - product Healthier Solutions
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
    And I click on Application form of selected quotation then see and download Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched and verify Hospital List Confirmation page
    And I check is monthly budget over and verify Quote Over Budget page

    Then I should see Aviva PMI policy within the past year page without any error
    And I select option to question Anyone covered insured under Aviva PMI policy within the past 12 months?
    And I verify elements and enter last Aviva policy details in case user had an Aviva policy within the past 12 months
    And I click on Save and Continue button
    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Request certificate of Insurance page and all elements displayed without any error
    And I upload Previous Medical Certificate file on Request certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Start application form page and all elements displayed without any error
    And I click on No button to question Complete application online?
    And I click on Save and Continue button
    Then I should see Complete application form page and all elements displayed without any error
    And I answer all questions on Complete application form page and upload application form file
    And I click on Save and Continue button
    Then I should see Submit to provider page and all elements displayed without any error
    And I click on Submit policy to provider button
    # Accept policy:
    Then I logout and login with provider "<provider_admin_acc>" to assess quote
    And I logout successfully
    # Back to journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    Then I should see Submit to provider page and all elements displayed without any error
    And I verify underwriting status details after submit to provider
    And I click on Save and Continue button
    Then I should see Payment setup page and all elements displayed without any error
    And I answer question Will use personal account to pay policy?
    And I verify elements and enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page and all elements displayed without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page and all elements displayed without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Demand certificate of Insurance page and all elements displayed without any error
    And I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page then see and download Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout then see and download Application form documents successfully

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
      | journey_data_file                                                                   | underwriting_style | underwriting_type | provider | product             | current_policy | system_admin_acc | provider_admin_acc |
      | aviva/regression/journey_regression_ID14B_Switch_Aviva_NoOnlineApplicationForm.json | Switch             | MORI              | Aviva    | Healthier Solutions | Yes            | System Admin     | Provider Admin One |
