  @smoke-client-journey
Feature:  As Organisation Admin Or Sales Adviser, I should be able to create client journey

  Background:
    Given I am on the Login page
    And I select a credential with Organisation Admin Two to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I should see Dashboard page with correct dashboard heading Organisation dashboard is displayed

  @smoke @smoke-axa @smoke-new @smoke-mori @smoke-new-mori-axa
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create New simple PMI MORI - Axa Health Journey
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

    Then I should see Consent page without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    Then I should see Start Date & Budget page without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>"
    And I select a quote of product "<provider>""<product>" on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I click on View Brochure of "<product>" quotation and see brochure successfully
    And I click on View Demands & needs of "<product>" quotation and see Demands & needs documents successfully
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation and see Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Axa Mori Declaration Confirmation page without any error
    And I click on Yes button to Client confirms declaration on Axa Mori Declaration Confirmation page
    And I click on Save and Continue button
    Then I should see Payment setup page without any error
    And I answer question Will use personal account to pay policy?
    And I enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page and see Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout and see Application form documents successfully

    Examples:
      | journey_data_file                                                      | underwriting_style | underwriting_type | provider   | product                         | current_policy | system_admin_acc |
      | axa/simple/journey_details_simplecase_New_Axa_MORI_InSpire.json        | New                | MORI              | AXA Health | inSpire                         | No             | System Admin     |
      | axa/simple/journey_details_simplecase_New_Axa_MORI_PersonalHealth.json | New                | MORI              | AXA Health | Personal Health                 | No             | System Admin     |
      | axa/simple/journey_details_simplecase_New_Axa_MORI_HealthForYou.json   | New                | MORI              | AXA Health | health-on-line - Health for You | No             | System Admin     |

  @smoke @smoke-axa @smoke-new @smoke-fmu @smoke-new-fmu-axa
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create New simple PMI FMU - Axa Health Journey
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

    Then I should see Consent page without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    Then I should see Start Date & Budget page without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>"
    And I select a quote of product "<provider>""<product>" on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I click on View Brochure of "<product>" quotation and see brochure successfully
    And I click on View Demands & needs of "<product>" quotation and see Demands & needs documents successfully
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation and see Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Axa FMU Disclosures page without any error
    And I answer all questions on Axa FMU Disclosures page
    And I click on Save and Continue button
    Then I should see Axa FMU Switch Declaration Confirmation page without any error
    And I click on Yes button to Client confirms declaration on Axa FMU Switch Declaration Confirmation page
    And I click on Save and Continue button
    Then I should see Payment setup page without any error
    And I answer question Will use personal account to pay policy?
    And I enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page and see Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout and see Application form documents successfully

    Examples:
      | journey_data_file                                                     | underwriting_style | underwriting_type | provider   | product                         | current_policy | system_admin_acc |
      | axa/simple/journey_details_simplecase_New_Axa_FMU_InSpire.json        | New                | FMU               | AXA Health | inSpire                         | No             | System Admin     |
      | axa/simple/journey_details_simplecase_New_Axa_FMU_PersonalHealth.json | New                | FMU               | AXA Health | Personal Health                 | No             | System Admin     |
      | axa/simple/journey_details_simplecase_New_Axa_FMU_HealthForYou.json   | New                | FMU               | AXA Health | health-on-line - Health for You | No             | System Admin     |

  @smoke @smoke-axa @smoke-switch @smoke-mori @smoke-switch-mori-axa
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create Switch simple PMI MORI - Axa Health Journey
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

    Then I should see Consent page without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    And I click on Save and Continue button on Switch Declarations modal
    Then I should see Start Date & Budget page without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>"
    And I select a quote of product "<provider>""<product>" on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I click on View Brochure of "<product>" quotation and see brochure successfully
    And I click on View Demands & needs of "<product>" quotation and see Demands & needs documents successfully
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation and see Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Request certificate of Insurance page without any error
    And I upload Previous Medical Certificate file on Request certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Start application form page without any error
    And I click on Yes button to question Complete application online?
    And I click on Save and Continue button
    Then I should see Axa Switch disclosures page without any error
    And I answer all questions on Axa Switch disclosures page
    And I click on Save and Continue button
    Then I should see Axa FMU Switch Declaration Confirmation page without any error
    And I click on Yes button to Client confirms declaration on Axa FMU Switch Declaration Confirmation page
    And I click on Save and Continue button
    Then I should see Submit to provider page without any error
    And I click on Submit policy to provider button
    # Accept policy:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    And I click on meat ball icon at the row of Policy of client
    And I click on Accept button on Policy flyout panel
    And I logout successfully
    # Back to journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    Then I should see Submit to provider page without any error
    And I verify submit to provider helper text
    And I click on Save and Continue button
    Then I should see Payment setup page without any error
    And I answer question Will use personal account to pay policy?
    And I enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Demand certificate of Insurance page without any error
    And I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page and see Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout and see Application form documents successfully

    Examples:
      | journey_data_file                                                         | underwriting_style | underwriting_type | provider   | product                         | current_policy | system_admin_acc | provider_admin_acc |
      | axa/simple/journey_details_simplecase_Switch_Axa_MORI_InSpire.json        | Switch             | MORI              | AXA Health | inSpire                         | Yes            | System Admin     | axaProvider Admin  |
      | axa/simple/journey_details_simplecase_Switch_Axa_MORI_PersonalHealth.json | Switch             | MORI              | AXA Health | Personal Health                 | Yes            | System Admin     | axaProvider Admin  |
      | axa/simple/journey_details_simplecase_Switch_Axa_MORI_HealthForYou.json   | Switch             | MORI              | AXA Health | health-on-line - Health for You | Yes            | System Admin     | axaProvider Admin  |

  @smoke @smoke-axa @smoke-switch @smoke-fmu @smoke-switch-fmu-axa
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create Switch simple PMI FMU - Axa Health Journey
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

    Then I should see Consent page without any error
    And I click on Yes button to Client consent received
    And I click on Save and Continue button
    Then I should see Client Details page without any error
    And I enter Postcode, select address and answer all questions
    And I click on Save and Continue button
    Then I should see Applicants page without any error
    And I add partner and dependant in case client has a partner or dependant
    And I click on Save and Continue button
    Then I should see Current Policy page without any error
    And I click on "<current_policy>" option to Client has a current policy
    And I enter current policy details in case client has current policy
    And I click on Save and Continue button
    Then I should see Medical History page without any error
    And I answer all questions on Medical History page
    And I add Medical notes in case any applicants have medical history
    And I click on Save and Continue button
    Then I should see Patient Terminology page without any error
    And I click on Yes button to question Has the client confirmed they understand?
    And I click on Save and Continue button
    Then I should see Hospital Preference page without any error
    And I select first hospital in closet hospital list
    And I click on Save and Continue button
    Then I should see Underwriting Style page without any error
    And I select Underwriting Style, Underwriting Type and enter Note
    And I click on Save and Continue button
    And I click on Save and Continue button on Switch Declarations modal
    Then I should see Start Date & Budget page without any error
    And I enter Affordable Monthly Budget and select Start Date
    And I click on Save and Continue button
    Then I should see Quote comparison page without any error
    And I wait for all quotes loading successfully
    And I configure quote in case there are change in quote configuration
    And I get Quote Api Status via API with System admin account "<system_admin_acc>"
    And I should see quote results of "<provider>""<product>"
    And I select a quote of product "<provider>""<product>" on Quote comparison page
    And I click on Save and Continue button
    Then I should see Quotation summary page without any error
    And I should see quotation summary of "<provider>" "<product>" with default values
    And I edit the quote in case "<provider>" "<product>" quotation details change
    And I click on View Brochure of "<product>" quotation and see brochure successfully
    And I click on View Demands & needs of "<product>" quotation and see Demands & needs documents successfully
    And I click on Select button to select "<product>" quotation
    And I click on Application form of selected quotation and see Application form documents successfully
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

    Then I should see Underwriting summary page without any error
    And I should see policy Underwriting summary details without any error
    And I click on Save and Continue button
    Then I should see Request certificate of Insurance page without any error
    And I upload Previous Medical Certificate file on Request certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Start application form page without any error
    And I click on Yes button to question Complete application online?
    And I click on Save and Continue button
    Then I should see Axa Switch disclosures page without any error
    And I answer all questions on Axa Switch disclosures page
    And I click on Save and Continue button
    Then I should see Axa FMU Switch Declaration Confirmation page without any error
    And I click on Yes button to Client confirms declaration on Axa FMU Switch Declaration Confirmation page
    And I click on Save and Continue button
    Then I should see Submit to provider page without any error
    And I click on Submit policy to provider button
    # Accept policy:
    Then I logout successfully
    When I login with credential "<provider_admin_acc>" successfully
    And I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    And I click on meat ball icon at the row of Policy of client
    And I click on Accept button on Policy flyout panel
    And I logout successfully
    # Back to journey:
    When I login with valid credential successfully
    And I click on Journeys In Progress button on Dashboard page
    And I should see Journeys In Progress page without any error
    And I click on meat ball icon at the row of journey of client
    And I click on Resume Journey button on Journey in progress flyout panel

    Then I should see Submit to provider page without any error
    And I verify submit to provider helper text
    And I click on Save and Continue button
    Then I should see Payment setup page without any error
    And I answer question Will use personal account to pay policy?
    And I enter third party details in case third party pays for policy
    And I click on Save and Continue button
    Then I should see Direct debit guarantee page without any error
    And I enter all required fields of debit info on Direct debit guarantee page
    And I click on Save and Continue button
    Then I should see Policy exclusions page without any error
    And I click on Yes button to all questions on Policy exclusions page
    And I click on Save and Continue button
    Then I should see Demand certificate of Insurance page without any error
    And I click on Yes button to question PMC received and meets criteria on Demand certificate of Insurance page
    And I click on Save and Continue button
    Then I should see Onboard policy page without any error
    And I click on Submit application button
    Then I should see Onboard successfully text without any error
    And I click Print application button on Onboard policy page and see Application form documents successfully
    And I click on View policy button
    And I should see Awaiting Acceptance page with Policy detail flyout opened
    And I click Application form button on flyout and see Application form documents successfully

    Examples:
      | journey_data_file                                                         | underwriting_style | underwriting_type | provider   | product                         | current_policy | system_admin_acc | provider_admin_acc |
      | axa/simple/journey_details_simplecase_Switch_Axa_FMU_InSpire.json         | Switch             | FMU               | AXA Health | inSpire                         | Yes            | System Admin     | axaProvider Admin  |
      | axa/simple/journey_details_simplecase_Switch_Axa_FMU_PersonalHealth.json  | Switch             | FMU               | AXA Health | Personal Health                 | Yes            | System Admin     | axaProvider Admin  |
      | axa/simple/journey_details_simplecase_Switch_Axa_FMU_HealthForYou.json    | Switch             | FMU               | AXA Health | health-on-line - Health for You | Yes            | System Admin     | axaProvider Admin  |
