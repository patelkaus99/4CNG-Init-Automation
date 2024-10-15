@network-member-admin @dashboard
Feature:  As Network Member Admin, I should be able to verify all functionalities on Network Member Admin dashboard

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Invite Organisation window popup without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Send Invitation button on Dashboard page
    Then I should see Invite Organisation popup without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Network page > Members tab without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Active Organisations button on Dashboard page
    Then I should see Members tab under Network page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Network page > Invitations tab without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Pending Invitation button on Dashboard page
    Then I should see Invitations tab under Network page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Network page > Applications tab without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Pending Applications button on Dashboard page
    Then I should see Applications tab under Network page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Quotes Completed page window popup without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quotes Completed button on Dashboard page
    Then I should see Quotes Completed page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Journeys In Progress page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Journeys In Progress button on Dashboard page
    Then I should see Journeys In Progress page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Policies Sold page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on All Policies button on Dashboard page
    Then I should see All Policies page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Terms page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Acceptance page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Failed To Onboard page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Failed To Onboard button on Dashboard page
    Then I should see Failed To Onboard page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Manage Network page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Network button on Dashboard page
    Then I should see Details tab under Network page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to My Account page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on My Account button on Dashboard page
    Then I should see Details tab under My Account page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Documents page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Documents button on Dashboard page
    Then I should see Documents tab under Network page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Reports page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Reports button on Dashboard page
    Then I should see Reports page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Commission Rates page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Commission Rates button on Dashboard page
    Then I should see Commission Rates page without any error
    Examples:
      | user_role_name              |
      | Network Member AdminOne     |
      | Network Member AdminTwo     |
      | Network Member AdminThree   |