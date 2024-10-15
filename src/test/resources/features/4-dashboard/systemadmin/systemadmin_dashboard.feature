@dashboard @system-admin
Feature:  As System Admin, I should be able to verify all functionalities on System Admin dashboard

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Add Provider page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Add Provider button on Dashboard page
    Then I should see Add Provider page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Providers page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Providers button on Dashboard page
    Then I should see Manage Providers page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Add Network page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Add Network button on Dashboard page
    Then I should see Add Network page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Networks page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Networks button on Dashboard page
    Then I should see Manage Networks page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Organisations page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Organisations button on Dashboard page
    Then I should see Manage Organisations page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Leads page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Leads button on Dashboard page
    Then I should see Leads page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Clients page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Clients button on Dashboard page
    Then I should see Clients page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Terms page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Acceptance page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Failed To Onboard page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Failed To Onboard button on Dashboard page
    Then I should see Failed To Onboard page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Journeys In Progress page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Journeys In Progress button on Dashboard page
    Then I should see Journeys In Progress page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Quotes Completed page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quotes Completed button on Dashboard page
    Then I should see Quotes Completed page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to All Policies page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on All Policies button on Dashboard page
    Then I should see All Policies page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Reports page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Reports button on Dashboard page
    Then I should see Reports page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Quick Quote log page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quick Quote log button on Dashboard page
    Then I should see Quick Quote log page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to System Settings page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on System Settings button on Dashboard page
    Then I should see System Settings page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to User Administration page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on User Administration button on Dashboard page
    Then I should see Users page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Agency Codes page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Agency Codes button on Dashboard page
    Then I should see Agency Codes page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to My Account page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on My Account button on Dashboard page
    Then I should see Details tab under My Account page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Quotes API Status page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quotes API Status button on Dashboard page
    Then I should see Quotes API Status page without any error
    Examples:
      | user_role_name              |
      | System Admin                |
      | System Admin One            |
      | System Admin Two            |