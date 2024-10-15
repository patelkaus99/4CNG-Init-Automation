@smoke-client-journey
Feature:  As Organisation Admin Or Sales Adviser, I should be able to create client journey

  Background:
    Given I am on the Login page
    And I select a credential with Organisation Admin Two to login
    And I login with valid credential successfully
    And I get the authentication token via API
    And I should see Dashboard page with correct dashboard heading Organisation dashboard is displayed

  @smoke @smoke-vitality @smoke-new @smoke-mori @smoke-new-mori-vitality
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create New simple PMI MORI - VitalityHealth Journey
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
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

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

    Examples:
      | journey_data_file                                                 | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc |
      | vitality/simple/journey_details_simplecase_New_Vitality_MORI.json | New                | MORI              | VitalityHealth | Personal Health Care | No             | System Admin     |

  @smoke @smoke-vitality @smoke-new @smoke-fmu @smoke-new-fmu-vitality
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create New simple PMI FMU - VitalityHealth Journey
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
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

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

    Examples:
      | journey_data_file                                                | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc |
      | vitality/simple/journey_details_simplecase_New_Vitality_FMU.json | New                | FMU               | VitalityHealth | Personal Health Care | No             | System Admin     |

  @smoke @smoke-vitality @smoke-switch @smoke-mori @smoke-switch-mori-vitality
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create Switch simple PMI MORI - VitalityHealth Journey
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
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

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

    Examples:
      | journey_data_file                                                    | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc |
      | vitality/simple/journey_details_simplecase_Switch_Vitality_MORI.json | Switch             | MORI              | VitalityHealth | Personal Health Care | Yes            | System Admin     |

  @smoke @smoke-vitality @smoke-switch @smoke-fmu @smoke-switch-fmu-vitality
  Scenario Outline: I'm Organisation Admin Or Sales Adviser and I create Switch simple PMI FMU - VitalityHealth Journey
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
    And I click on Save and Continue button
    And I check is hospital reference matched
    And I check is monthly budget over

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

    Examples:
      | journey_data_file                                                    | underwriting_style | underwriting_type | provider       | product              | current_policy | system_admin_acc |
      | vitality/simple/journey_details_simplecase_Switch_Vitality_FMU.json  | Switch             | FMU               | VitalityHealth | Personal Health Care | Yes            | System Admin     |
