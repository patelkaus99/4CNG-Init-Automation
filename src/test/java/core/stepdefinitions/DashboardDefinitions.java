package core.stepdefinitions;

import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Dashboard.DashboardPage;
import io.cucumber.java.en.When;

public class DashboardDefinitions {
    private final DashboardPage dashboardPage;
    private final TestContext context;

    public DashboardDefinitions(TestContext context) {
        this.context = context;
        dashboardPage = PageFactoryManager.getDashboardPage(context.driver);
    }

    @When("I click on Add Provider button on Dashboard page")
    public void iClickOnAddProviderButtonOnDashboardPage() {
        dashboardPage.clickAddProviderButton();
    }

    @When("I click on Manage Providers button on Dashboard page")
    public void iClickOnManageProvidersButtonOnDashboardPage() {
        dashboardPage.clickManageProvidersButton();
    }

    @When("I click on Add Network button on Dashboard page")
    public void iClickOnAddNetworkButtonOnDashboardPage() {
        dashboardPage.clickAddNetworkButton();
    }

    @When("I click on Manage Networks button on Dashboard page")
    public void iClickOnManageNetworksButtonOnDashboardPage() {
        dashboardPage.clickManageNetworksButton();
    }

    @When("I click on Manage Organisations button on Dashboard page")
    public void iClickOnManageOrganisationsButtonOnDashboardPage() {
        dashboardPage.clickManageOrganisationsButton();
    }

    @When("I click on Send Invitation button on Dashboard page")
    public void iClickOnSendInvitationButtonOnDashboardPage() {
        dashboardPage.clickSendInvitationButton();
    }

    @When("I click on Active Organisations button on Dashboard page")
    public void iClickOnActiveOrganisationsButtonOnDashboardPage() {
        dashboardPage.clickActiveOrganisationsButton();
    }

    @When("I click on Pending Invitation button on Dashboard page")
    public void iClickOnPendingInvitationButtonOnDashboardPage() {
        dashboardPage.clickPendingInvitationsButton();
    }

    @When("I click on Pending Applications button on Dashboard page")
    public void iClickOnPendingApplicationsButtonOnDashboardPage() {
        dashboardPage.clickPendingApplicationsButton();
    }

    @When("I click on Create New Lead button on Dashboard page")
    public void iClickOnCreateNewLeadButtonOnDashboardPage() {
        dashboardPage.clickCreateNewLeadButton();
    }

    @When("I click on Manage Leads button on Dashboard page")
    public void iClickOnManageLeadsButtonOnDashboardPage() {
        dashboardPage.clickManageLeadsButton();
    }

    @When("I click on Manage Clients button on Dashboard page")
    public void iClickOnManageClientsButtonOnDashboardPage() {
        dashboardPage.clickManageClientsButton();
    }

    @When("I click on Quick Quote button on Dashboard page")
    public void iClickOnQuickQuoteButtonOnDashboardPage() {
        dashboardPage.clickQuickQuoteButton();
    }

    @When("I click on Journeys In Progress button on Dashboard page")
    public void iClickOnJourneysInProgressButtonOnDashboardPage() {
        dashboardPage.clickJourneysInProgressButton();
    }

    @When("I click on Quotes Completed button on Dashboard page")
    public void iClickOnQuotesCompletedButtonOnDashboardPage() {
        dashboardPage.clickQuotesCompletedButton();
    }

    @When("I click on All Policies button on Dashboard page")
    public void iClickOnAllPoliciesButtonOnDashboardPage() {
        dashboardPage.clickAllPoliciesButton();
    }

    @When("I click on Awaiting Terms button on Dashboard page")
    public void iClickOnAwaitingTermsButtonOnDashboardPage() {
        dashboardPage.clickAwaitingTermsButton();
    }

    @When("I click on Awaiting Acceptance button on Dashboard page")
    public void iClickOnAwaitingAcceptanceButtonOnDashboardPage() {
        dashboardPage.clickAwaitingAcceptanceButton();
    }

    @When("I click on Failed To Onboard button on Dashboard page")
    public void iClickOnFailedToOnboardButtonOnDashboardPage() {
        dashboardPage.clickFailedToOnboardButton();
    }

    @When("I click on System Settings button on Dashboard page")
    public void iClickOnSystemSettingsButtonOnDashboardPage() {
        dashboardPage.clickSystemSettingsButton();
    }

    @When("I click on My Account button on Dashboard page")
    public void iClickOnMyAccountButtonOnDashboardPage() {
        dashboardPage.clickMyAccountButton();
    }

    @When("I click on Manage My Settings button on Dashboard page")
    public void iClickOnManageMySettingsButtonOnDashboardPage() {
        dashboardPage.clickManageMySettingsButton();
    }

    @When("I click on Manage My Organisation button on Dashboard page")
    public void iClickOnManageMyOrganisationButtonOnDashboardPage() {
        dashboardPage.clickManageMyOrganisationButton();
    }

    @When("I click on Manage Provider button on Dashboard page")
    public void iClickOnManageProviderButtonOnDashboardPage() {
        dashboardPage.clickManageProviderButton();
    }

    @When("I click on Manage Network button on Dashboard page")
    public void iClickOnManageNetworkButtonOnDashboardPage() {
        dashboardPage.clickManageNetworkButton();
    }

    @When("I click on User Administration button on Dashboard page")
    public void iClickOnUserAdministrationButtonOnDashboardPage() {
        dashboardPage.clickUserAdministrationButton();
    }

    @When("I click on Agency Codes button on Dashboard page")
    public void iClickOnAgencyCodesButtonOnDashboardPage() {
        dashboardPage.clickAgencyCodesButton();
    }

    @When("I click on Documents button on Dashboard page")
    public void iClickOnDocumentsButtonOnDashboardPage() {
        dashboardPage.clickDocumentsButton();
    }

    @When("I click on Commission Rates button on Dashboard page")
    public void iClickOnCommissionRatesButtonOnDashboardPage() {
        dashboardPage.clickCommissionRatesButton();
    }

    @When("I click on Quotes API Status button on Dashboard page")
    public void iClickOnQuotesAPIStatusButtonOnDashboardPage() {
        dashboardPage.clickQuoteAPIStatusButton();
    }

    @When("I click on Provider Contact Details button on Dashboard page")
    public void iClickOnProviderContactDetailsButtonOnDashboardPage() {
        dashboardPage.clickProviderContactDetailsButton();
    }

    @When("I click on Reports button on Dashboard page")
    public void iClickOnReportsButtonOnDashboardPage() {
        dashboardPage.clickReportsButton();
    }

    @When("I click on Quick Quote log button on Dashboard page")
    public void iClickOnQuickQuoteLogButtonOnDashboardPage() {
        dashboardPage.clickQuickQuoteLogButton();
    }

    @When("I click on Sales Premium report button on Dashboard page")
    public void iClickOnSalesPremiumReportButtonOnDashboardPage() {
        dashboardPage.clickSalesPremiumButton();
    }

    @When("I click on All Policies report button on Dashboard page")
    public void iClickOnAllPoliciesReportButtonOnDashboardPage() {
        dashboardPage.clickAllPoliciesReportButton();
    }

    @When("I click on Sales By Product reports button on Dashboard page")
    public void iClickOnSalesByProductReportsButtonOnDashboardPage() {
        dashboardPage.clickSalesByProductButton();
    }
}