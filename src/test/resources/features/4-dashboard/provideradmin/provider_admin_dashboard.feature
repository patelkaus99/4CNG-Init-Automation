@dashboard @provider-admin
Feature:  As Provider Admin, I should be able to verify all functionalities on Provider Admin dashboard

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to All Policies page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on All Policies button on Dashboard page
    Then I should see All Policies page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Terms page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Terms button on Dashboard page
    Then I should see Awaiting Terms page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Awaiting Acceptance page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Awaiting Acceptance button on Dashboard page
    Then I should see Awaiting Acceptance page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Failed To Onboard page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Failed To Onboard button on Dashboard page
    Then I should see Failed To Onboard page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Sales Premium report page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Sales Premium report button on Dashboard page
    Then I should see Sales Premium report page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Sales Policies report page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on All Policies report button on Dashboard page
    Then I should see Sales Policies report page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Sales By Product reports page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Sales By Product reports button on Dashboard page
    Then I should see Sales By Product reports page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Providers page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Manage Provider button on Dashboard page
    Then I should see Details tab under Providers page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to My Account page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on My Account button on Dashboard page
    Then I should see Details tab under My Account page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to User Administration page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on User Administration button on Dashboard page
    Then I should see Users tab under Provider page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |

  @smoke @demo
  Scenario Outline:  I'm "<user_role_name>" and I should be navigated to Agency Codes page without any Error
    Given I am on the Login page
    And I select a credential with "<user_role_name>" to login
    And I login with valid credential successfully
    When I click on Agency Codes button on Dashboard page
    Then I should see Agency Codes page without any error
    Examples:
      | user_role_name              |
      | Provider Admin One          |
      | Provider Admin Two          |
      | Provider Admin Three        |