package core.stepdefinitions;

import core.context.TestContext;

import core.pages.NavigationBar.HeaderBar;
import core.pages.Login.LoginPage;
import core.pages.Registration.RegistrationCompanyDetailsPage;
import core.pages.Registration.RegistrationContactDetailsPage;
import core.pages.Registration.RegistrationSubmitPage;
import core.pages.AddProvider.AddProviderPage;
import core.pages.Providers.ManageProvidersPage;
import core.pages.AddNetwork.AddNetworkPage;
import core.pages.Networks.ManageNetworksPage;
import core.pages.Organisations.ManageOrganisationsPage;
import core.pages.AddLead.AddLeadPage;
import core.pages.Leads.ManageLeadsPage;
import core.pages.Clients.ManageClientsPage;
import core.pages.QuickQuote.QuickQuoteApplicantForm;
import core.pages.JourneysInProgress.JourneysInProgressPage;
import core.pages.Quotes.QuotesCompletedPage;
import core.pages.QuickQuoteLog.QuickQuoteLogPage;
import core.pages.Policies.AllPoliciesPage;
import core.pages.Policies.AwaitingAcceptancePage;
import core.pages.Policies.AwaitingTermsPage;
import core.pages.Policies.FailedToOnboardPage;
import core.pages.SystemSettingsPage.SystemSettingsPage;
import core.pages.MyAccount.MyAccountDetailsTab;
import core.pages.MyAccount.MyAccountSettingsTab;
import core.pages.ManageMyOrganisation.*;
import core.pages.ManageProvider.*;
import core.pages.ManageNetwork.*;
import core.pages.Users.UserAdministrationPage;
import core.pages.AgencyCodes.AgencyCodesPage;
import core.pages.DealCodes.DealCodesPage;
import core.pages.ApiStatus.QuoteAPIStatusPage;
import core.pages.ProviderContactDetails.ProviderContactDetailsPage;
import core.pages.Reports.*;
import core.pages.CommissionRates.CommissionRatesPage;

import core.pages.generic.FlashMessage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BaseDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final HeaderBar headerBar;
    private final LoginPage loginPage;
    private final RegistrationCompanyDetailsPage registrationCompanyDetailsPage;
    private final RegistrationContactDetailsPage registrationContactDetailsPage;
    private final RegistrationSubmitPage registrationSubmitPage;
    private final AddProviderPage addProviderPage;
    private final ManageProvidersPage manageProvidersPage;
    private final AddNetworkPage addNetworkPage;
    private final ManageNetworksPage manageNetworksPage;
    private final ManageOrganisationsPage manageOrganisationsPage;
    private final ManageLeadsPage manageLeadsPage;
    private final AddLeadPage addLeadPage;
    private final ManageClientsPage manageClientsPage;
    private final QuickQuoteApplicantForm quickQuotePage;
    private final JourneysInProgressPage journeysInProgressPage;
    private final QuotesCompletedPage quotesCompletedPage;
    private final AllPoliciesPage allPoliciesPage;
    private final AwaitingTermsPage awaitingTermsPage;
    private final AwaitingAcceptancePage awaitingAcceptancePage;
    private final FailedToOnboardPage failedToOnboardPage;
    private final SystemSettingsPage systemSettingsPage;
    private final MyAccountDetailsTab myAccountDetailsTab;
    private final MyAccountSettingsTab myAccountSettingsTab;
    private final MyOrganisationDetailsTab myOrganisationDetailsTab;
    private final MyOrganisationClientJourneysTab myOrganisationClientJourneysTab;
    private final MyOrganisationUsersTab myOrganisationUsersTab;
    private final ProviderDetailsTab providerDetailsTab;
    private final ProviderUsersTab providerUsersTab;
    private final InviteOrganisationsPopup inviteOrganisationsPopup;
    private final NetworkMembersTab networkMembersTab;
    private final NetworkInvitationsTab networkInvitationsTab;
    private final NetworkApplicationsTab networkApplicationsTab;
    private final NetworkDocumentsTab networkDocumentsTab;
    private final NetworkDetailsTab networkDetailsTab;
    private final NetworkUsersTab networkUsersTab;
    private final UserAdministrationPage userAdministrationPage;
    private final AgencyCodesPage agencyCodesPage;
    private final DealCodesPage dealCodesPage;
    private final QuoteAPIStatusPage quoteAPIStatusPage;
    private final ProviderContactDetailsPage providerContactDetailsPage;
    private final ReportsSalesPremiumsTab reportsSalesPremiumsTab;
    private final ReportsSalesPoliciesTab reportsSalesPoliciesTab;
    private final ReportsSalesProductsTab reportsSalesProductsTab;
    private final ReportsCommissionTab reportsCommissionTab;
    private final QuickQuoteLogPage quickQuoteLogPage;
    private final CommissionRatesPage commissionRatesPage;

    public BaseDefinitions(TestContext context) {
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        headerBar = new HeaderBar(context.driver);
        loginPage = new LoginPage(context.driver);
        registrationCompanyDetailsPage = new RegistrationCompanyDetailsPage(context.driver);
        registrationContactDetailsPage = new RegistrationContactDetailsPage(context.driver);
        registrationSubmitPage = new RegistrationSubmitPage(context.driver);
        addProviderPage = new AddProviderPage(context.driver);
        manageProvidersPage = new ManageProvidersPage(context.driver);
        addNetworkPage = new AddNetworkPage(context.driver);
        manageNetworksPage = new ManageNetworksPage(context.driver);
        manageOrganisationsPage = new ManageOrganisationsPage(context.driver);
        manageLeadsPage = new ManageLeadsPage(context.driver);
        addLeadPage = new AddLeadPage(context.driver);
        manageClientsPage = new ManageClientsPage(context.driver);
        quickQuotePage = new QuickQuoteApplicantForm(context.driver);
        journeysInProgressPage = new JourneysInProgressPage(context.driver);
        quotesCompletedPage = new QuotesCompletedPage(context.driver);
        allPoliciesPage = new AllPoliciesPage(context.driver);
        awaitingTermsPage = new AwaitingTermsPage(context.driver);
        awaitingAcceptancePage = new AwaitingAcceptancePage(context.driver);
        failedToOnboardPage = new FailedToOnboardPage(context.driver);
        systemSettingsPage = new SystemSettingsPage(context.driver);
        myAccountDetailsTab = new MyAccountDetailsTab(context.driver);
        myAccountSettingsTab = new MyAccountSettingsTab(context.driver);
        myOrganisationDetailsTab = new MyOrganisationDetailsTab(context.driver);
        myOrganisationClientJourneysTab = new MyOrganisationClientJourneysTab(context.driver);
        myOrganisationUsersTab = new MyOrganisationUsersTab(context.driver);
        providerDetailsTab = new ProviderDetailsTab(context.driver);
        providerUsersTab = new ProviderUsersTab(context.driver);
        inviteOrganisationsPopup = new InviteOrganisationsPopup(context.driver);
        networkMembersTab = new NetworkMembersTab(context.driver);
        networkInvitationsTab = new NetworkInvitationsTab(context.driver);
        networkApplicationsTab = new NetworkApplicationsTab(context.driver);
        networkDocumentsTab = new NetworkDocumentsTab(context.driver);
        networkDetailsTab = new NetworkDetailsTab(context.driver);
        networkUsersTab = new NetworkUsersTab(context.driver);
        userAdministrationPage = new UserAdministrationPage(context.driver);
        agencyCodesPage = new AgencyCodesPage (context.driver);
        dealCodesPage = new DealCodesPage(context.driver);
        quoteAPIStatusPage = new QuoteAPIStatusPage(context.driver);
        providerContactDetailsPage = new ProviderContactDetailsPage(context.driver);
        reportsSalesPremiumsTab = new ReportsSalesPremiumsTab(context.driver);
        reportsSalesPoliciesTab = new ReportsSalesPoliciesTab(context.driver);
        reportsSalesProductsTab = new ReportsSalesProductsTab(context.driver);
        reportsCommissionTab = new ReportsCommissionTab(context.driver);
        quickQuoteLogPage = new QuickQuoteLogPage(context.driver);
        commissionRatesPage = new CommissionRatesPage(context.driver);
    }

    @Then("I should not see any error message")
    public void iShouldNotSeeAnyErrorMessage() {
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");
    }

    @When("I click on Bell icon in header bar")
    public void iClickOnBellIconInHeaderBar() {
        headerBar.clickNotificationBellButton();
    }

    @Then("I should see in-app notification dropdown is displayed")
    public void iShouldSeeInAppNotificationDropdownIsDisplayed() {
        context.softAssertion.assertTrue(headerBar.isInappNotificationDisplayed(), "In-app notification dropdown is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed when open in-app notification");
    }

    @Then("I should see Login page without any error")
    public void iShouldSeeLoginPageWithoutAnyError() {
        context.softAssertion.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Login] Error message is displayed when navigating to page");
    }

    @Then("I should see Register Company Details page without any error")
    public void iShouldSeeRegisterCompanyDetailsPageWithoutAnyError() {
        context.softAssertion.assertTrue(registrationCompanyDetailsPage.isRegistrationCompanyDetailsPageDisplayed(),
                "Registration Company Details page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Registration Company Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Register Contact Details page without any error")
    public void iShouldSeeRegisterContactDetailsPageWithoutAnyError() {
        context.softAssertion.assertTrue(registrationContactDetailsPage.isRegistrationContactDetailsPageDisplayed(),
                "Registration Contact Details page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Registration Contact Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Register Submit page without any error")
    public void iShouldSeeRegisterSubmitPageWithoutAnyError() {
        context.softAssertion.assertTrue(registrationSubmitPage.isRegistrationSubmitPageDisplayed(),
                "Registration Submit page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Registration Submit] Error message is displayed when navigating to page");
    }

    @Then("I should see Add Provider page without any error")
    public void iShouldSeeAddProviderPageWithoutAnyError() {
        context.softAssertion.assertTrue(addProviderPage.isAddProviderPageDisplayed(), "Add Provider page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Add Provider] Error message is displayed when navigating to page");
    }

    @Then("I should see Manage Providers page without any error")
    public void iShouldSeeManageProvidersPageWithoutAnyError() {
        context.softAssertion.assertTrue(manageProvidersPage.isManageProvidersPageDisplayed(), "Manage Providers page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Manage Providers] Error message is displayed when navigating to page");
    }

    @Then("I should see Add Network page without any error")
    public void iShouldSeeAddNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(addNetworkPage.isAddNetworkPageDisplayed(), "Add Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Add Network] Error message is displayed when navigating to page");
    }

    @Then("I should see Manage Networks page without any error")
    public void iShouldSeeManageNetworksPageWithoutAnyError() {
        context.softAssertion.assertTrue(manageNetworksPage.isManageNetworksPageDisplayed(), "Manage Networks page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Manage Networks] Error message is displayed when navigating to page");
    }

    @Then("I should see Manage Organisations page without any error")
    public void iShouldSeeManageOrganisationsPageWithoutAnyError() {
        context.softAssertion.assertTrue(manageOrganisationsPage.isManageOrganisationsPageDisplayed(), "Manage Organisations page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Manage Organisations] Error message is displayed when navigating to page");
    }

    @Then("I should see Add Lead page without any error")
    public void iShouldSeeAddLeadPageWithoutAnyError() {
        context.softAssertion.assertTrue(addLeadPage.isAddLeadPageDisplayed(), "Add Lead page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Add Lead] Error message is displayed when navigating to page");
    }

    @Then("I should see Leads page without any error")
    public void iShouldSeeLeadsPageWithoutAnyError() {
        context.softAssertion.assertTrue(manageLeadsPage.isManageLeadPageDisplayed(), "Manage Leads page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Manage Leads] Error message is displayed when navigating to page");
    }

    @Then("I should see Clients page without any error")
    public void iShouldSeeClientsPageWithoutAnyError() {
        context.softAssertion.assertTrue(manageClientsPage.isManageClientsPageDisplayed(), "Manage Clients page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Manage Clients] Error message is displayed when navigating to page");
    }

    @Then("I should see Quick Quote page without any error")
    public void iShouldSeeQuickQuotePageWithoutAnyError() {
        context.softAssertion.assertTrue(quickQuotePage.isQuickQuotePageDisplayed(), "Quick Quote page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quick Quote] Error message is displayed when navigating to page");
    }

    @Then("I should see Journeys In Progress page without any error")
    public void iShouldSeeJourneysInProgressPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeysInProgressPage.isJourneysInProgressPageDisplayed(), "Journeys In Progress page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Journeys In Progress] Error message is displayed when navigating to page");
    }

    @Then("I should see Quotes Completed page without any error")
    public void iShouldSeeQuotesCompletedPageWithoutAnyError() {
        context.softAssertion.assertTrue(quotesCompletedPage.isQuotesCompletedPageDisplayed(), "Quotes Completed page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quotes Completed] Error message is displayed when navigating to page");
    }

    @Then("I should see Quick Quote log page without any error")
    public void iShouldSeeQuickQuoteLogPageWithoutAnyError() {
        context.softAssertion.assertTrue(quickQuoteLogPage.isQuickQuoteLogPageDisplayed(), "Quick Quote log page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Quick Quote log] Error message is displayed when navigating to page");
    }

    @Then("I should see All Policies page without any error")
    public void iShouldSeeAllPoliciesPageWithoutAnyError() {
        context.softAssertion.assertTrue(allPoliciesPage.isAllPoliciesPageDisplayed(), "All policies page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[All policies] Error message is displayed when navigating to page");
    }

    @Then("I should see Awaiting Terms page without any error")
    public void iShouldSeeAwaitingTermsPageWithoutAnyError() {
        context.softAssertion.assertTrue(awaitingTermsPage.isAwaitingTermsPageDisplayed(), "Awaiting Terms page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Awaiting Terms] Error message is displayed when navigating to page");
    }

    @Then("I should see Awaiting Acceptance page without any error")
    public void iShouldSeeAwaitingAcceptancePageWithoutAnyError() {
        context.softAssertion.assertTrue(awaitingAcceptancePage.isAwaitingAcceptancePageDisplayed(), "Awaiting Acceptance page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Awaiting Acceptance] Error message is displayed when navigating to page");
    }

    @Then("I should see Failed To Onboard page without any error")
    public void iShouldSeeFailedToOnboardPageWithoutAnyError() {
        context.softAssertion.assertTrue(failedToOnboardPage.isFailedToOnboardPageDisplayed(), "Failed To Onboard page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Failed To Onboard] Error message is displayed when navigating to page");
    }

    @Then("I should see System Settings page without any error")
    public void iShouldSeeSystemSettingsPageWithoutAnyError() {
        context.softAssertion.assertTrue(systemSettingsPage.isSystemSettingsPageDisplayed(), "System Settings page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[System Settings] Error message is displayed when navigating to page");
    }

    @Then("I should see Details tab under My Account page without any error")
    public void iShouldSeeDetailsTabUnderMyAccountPageWithoutAnyError() {
        context.softAssertion.assertTrue(myAccountDetailsTab.isMyAccountDetailsPageDisplayed(), "Details tab under My Account page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[My Account][Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Settings tab under My Account page without any error")
    public void iShouldSeeSettingsTabUnderMyAccountPageWithoutAnyError() {
        context.softAssertion.assertTrue(myAccountSettingsTab.isMyAccountSettingsPageDisplayed(), "Settings tab under My Account page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[My Account][Settings] Error message is displayed when navigating to page");
    }

    @Then("I should see Details tab under Organisation page without any error")
    public void iShouldSeeDetailsTabUnderOrganisationPageWithoutAnyError() {
        context.softAssertion.assertTrue(myOrganisationDetailsTab.isOrganisationDetailsPageDisplayed(),
                "Details tab under Organisation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Organisation][Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Clients Journeys tab under Organisation page without any error")
    public void iShouldSeeClientsJourneysTabUnderOrganisationPageWithoutAnyError() {
        context.softAssertion.assertTrue(myOrganisationClientJourneysTab.isOrganisationClientJourneysPageDisplayed(),
                "Clients Journeys tab under Organisation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Organisation][Clients Journeys] Error message is displayed when navigating to page");
    }

    @Then("I should see Users tab under Organisation page without any error")
    public void iShouldSeeUsersTabUnderOrganisationPageWithoutAnyError() {
        context.softAssertion.assertTrue(myOrganisationUsersTab.isOrganisationUsersPageDisplayed(), "Users tab under Organisation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Organisation][Users] Error message is displayed when navigating to page");
    }

    @Then("I should see Details tab under Providers page without any error")
    public void iShouldSeeDetailsTabUnderProvidersPageWithoutAnyError() {
        context.softAssertion.assertTrue(providerDetailsTab.isProviderDetailsPageDisplayed(), "Details tab under Provider page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Provider][Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Users tab under Provider page without any error")
    public void iShouldSeeUsersTabUnderProviderPageWithoutAnyError() {
        context.softAssertion.assertTrue(providerUsersTab.isProviderUsersPageDisplayed(), "Users tab under Organisation page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Provider][Users] Error message is displayed when navigating to page");
    }

    @Then("I should see Details tab under Network page without any error")
    public void iShouldSeeDetailsTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkDetailsTab.isNetworkDetailsPageDisplayed(), "Details tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Invite Organisation popup without any error")
    public void iShouldSeeInviteOrganisationPopupWithoutAnyError() {
        context.softAssertion.assertTrue(inviteOrganisationsPopup.isInviteOrganisationsPopupDisplayed(), "Invite Organisations popup is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Invite Organisation] Error message is displayed when navigating to page");
    }

    @Then("I should see Members tab under Network page without any error")
    public void iShouldSeeMembersTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkMembersTab.isNetworkMembersPageDisplayed(), "Members tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Members] Error message is displayed when navigating to page");
    }

    @Then("I should see Invitations tab under Network page without any error")
    public void iShouldSeeInvitationsTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkInvitationsTab.isNetworkInvitationsPageDisplayed(), "Invitations tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Invitations] Error message is displayed when navigating to page");
    }

    @Then("I should see Applications tab under Network page without any error")
    public void iShouldSeeApplicationsTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkApplicationsTab.isNetworkApplicationsPageDisplayed(),
                "Applications tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Applications] Error message is displayed when navigating to page");
    }

    @Then("I should see Documents tab under Network page without any error")
    public void iShouldSeeDocumentsTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkDocumentsTab.isNetworkDocumentsPageDisplayed(),"Documents tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Documents] Error message is displayed when navigating to page");
    }

    @Then("I should see Users tab under Network page without any error")
    public void iShouldSeeUsersTabUnderNetworkPageWithoutAnyError() {
        context.softAssertion.assertTrue(networkUsersTab.isNetworkUsersPageDisplayed(), "Users tab under Network page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Network][Users] Error message is displayed when navigating to page");
    }

    @Then("I should see Users page without any error")
    public void iShouldSeeUsersPageWithoutAnyError() {
        context.softAssertion.assertTrue(userAdministrationPage.isUserAdministrationPageDisplayed(), "Users page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Users] Error message is displayed when navigating to page");
    }

    @Then("I should see Agency Codes page without any error")
    public void iShouldSeeAgencyCodesPageWithoutAnyError() {
        context.softAssertion.assertTrue(agencyCodesPage.isAgencyCodesPageDisplayed(), "Policies Sold page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Agency Codes] Error message is displayed when navigating to page");
    }

    @Then("I should see Deal Codes page without any error")
    public void iShouldSeeDealCodesPageWithoutAnyError() {
        context.softAssertion.assertTrue(dealCodesPage.isDealCodesPageDisplayed(), "Deal Codes page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Deal Codes] Error message is displayed when navigating to page");
    }

    @Then("I should see Quotes API Status page without any error")
    public void iShouldSeeQuotesAPIStatusPageWithoutAnyError() {
        context.softAssertion.assertTrue(quoteAPIStatusPage.isQuoteAPIStatusPageDisplayed(), "Quotes API Status page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(8000), "[Quotes API Status] Error message is displayed when navigating to page");
    }

    @Then("I should see Provider Contact Details page without any error")
    public void iShouldSeeProviderContactDetailsPageWithoutAnyError() {
        context.softAssertion.assertTrue(providerContactDetailsPage.isProviderContactDetailsPageDisplayed(), "Provider Contact Details page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Provider Contact Details] Error message is displayed when navigating to page");
    }

    @Then("I should see Reports page without any error")
    public void iShouldSeeReportsPageWithoutAnyError() {
        context.softAssertion.assertTrue(reportsSalesPremiumsTab.isReportsSalesPremiumsPageDisplayed(), "Report page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Reports] Error message is displayed when navigating to page");
    }

    @Then("I should see Commission Rates page without any error")
    public void iShouldSeeCommissionRatesPageWithoutAnyError() {
        context.softAssertion.assertTrue(commissionRatesPage.isCommissionRatesPageDisplayed(), "Commission Rates page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Commission Rates] Error message is displayed when navigating to page");
    }

    @Then("I should see Sales Premium report page without any error")
    public void iShouldSeeSalesPremiumReportPageWithoutAnyError() {
        context.softAssertion.assertTrue(reportsSalesPremiumsTab.isReportsSalesPremiumsPageDisplayed(),
                "Sales > Premiums tab under Report page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Reports][Sales > Premiums] Error message is displayed when navigating to page");
    }

    @Then("I should see Sales Policies report page without any error")
    public void iShouldSeeSalesPoliciesReportPageWithoutAnyError() {
        context.softAssertion.assertTrue(reportsSalesPoliciesTab.isReportsSalesPoliciesPageDisplayed(),
                "Sales > Policies tab under Report page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Reports][Sales > Policies] Error message is displayed when navigating to page");
    }

    @Then("I should see Sales By Product reports page without any error")
    public void iShouldSeeSalesByProductReportsPageWithoutAnyError() {
        context.softAssertion.assertTrue(reportsSalesProductsTab.isReportsSalesProductsPageDisplayed(),
                "Sales > Products tab under Report page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Reports][Sales > Products] Error message is displayed when navigating to page");
    }

    @Then("I should see Commission reports page without any error")
    public void iShouldSeeCommissionReportsPageWithoutAnyError() {
        context.softAssertion.assertTrue(reportsCommissionTab.isReportsCommissionPageDisplayed(), "Commission tab under Report page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Reports][Commission] Error message is displayed when navigating to page");
    }

    @Then("I logout successfully")
    public void iLogoutSuccessfully() {
        headerBar.clickLogoutButton();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Logout Unsuccessfully");
    }
}
