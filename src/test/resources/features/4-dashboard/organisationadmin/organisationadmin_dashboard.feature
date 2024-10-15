@dashboard @organisation-admin
Feature:  As Organisation Admin, I should be able to verify all functionalities on Organisation Admin dashboard

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Quick Quote page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quick Quote button on Dashboard page
    Then I should see Quick Quote page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Add Lead page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Create New Lead button on Dashboard page
    Then I should see Add Lead page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Leads page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Leads button on Dashboard page
    Then I should see Leads page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Reports page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Reports button on Dashboard page
    Then I should see Reports page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Journeys In Progress page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Journeys In Progress button on Dashboard page
    Then I should see Journeys In Progress page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Clients Journeys tab under Organisation page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Quotes Completed button on Dashboard page
    Then I should see Clients Journeys tab under Organisation page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Clients page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Clients button on Dashboard page
    Then I should see Clients page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to All Policies page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on All Policies button on Dashboard page
    Then I should see All Policies page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Terms page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Acceptance page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Failed To Onboard page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Failed To Onboard button on Dashboard page
    Then I should see Failed To Onboard page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to My Account page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on My Account button on Dashboard page
    Then I should see Details tab under My Account page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Organisation page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage My Organisation button on Dashboard page
    Then I should see Details tab under Organisation page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Users tab under Organisation page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on User Administration button on Dashboard page
    Then I should see Users tab under Organisation page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Commission Rates page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Commission Rates button on Dashboard page
    Then I should see Commission Rates page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Provider Contact Details page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Provider Contact Details button on Dashboard page
    Then I should see Provider Contact Details page without any error
    Examples:
      | user_role_name              |
      | Organisation Admin One      |
      | Organisation Admin Two      |
      | Organisation Admin Three    |