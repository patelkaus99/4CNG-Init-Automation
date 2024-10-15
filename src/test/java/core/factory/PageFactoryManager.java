package core.factory;

import org.openqa.selenium.WebDriver;

import core.pages.generic.FlashMessage;
import core.pages.generic.ConfirmationPopup;
import core.pages.NavigationBar.HeaderBar;
import core.pages.Login.LoginPage;
import core.pages.Registration.*;
import core.pages.Dashboard.DashboardPage;
import core.pages.AddProvider.AddProviderPage;
import core.pages.Providers.ManageProvidersPage;
import core.pages.AddNetwork.AddNetworkPage;
import core.pages.Networks.ManageNetworksPage;
import core.pages.Organisations.ManageOrganisationsPage;
import core.pages.AddLead.AddLeadPage;
import core.pages.Leads.ManageLeadsPage;
import core.pages.Leads.CommenceJourneyPopup;
import core.pages.Leads.LeadDetailFlyout;
import core.pages.Clients.ManageClientsPage;
import core.pages.QuickQuote.QuickQuoteApplicantForm;
import core.pages.QuickQuote.QuickQuoteProviderSection;
import core.pages.JourneysInProgress.JourneysInProgressPage;
import core.pages.Quotes.QuotesCompletedPage;
import core.pages.Policies.AllPoliciesPage;
import core.pages.Policies.AwaitingTermsPage;
import core.pages.Policies.AwaitingAcceptancePage;
import core.pages.Policies.FailedToOnboardPage;
import core.pages.SystemSettingsPage.SystemSettingsPage;
import core.pages.MyAccount.MyAccountDetailsTab;
import core.pages.MyAccount.MyAccountSettingsTab;
import core.pages.ManageMyOrganisation.MyOrganisationDetailsTab;
import core.pages.ManageMyOrganisation.MyOrganisationClientJourneysTab;
import core.pages.ManageMyOrganisation.MyOrganisationUsersTab;
import core.pages.ManageProvider.ProviderDetailsTab;
import core.pages.ManageProvider.ProviderUsersTab;
import core.pages.ManageNetwork.InviteOrganisationsPopup;
import core.pages.ManageNetwork.NetworkMembersTab;
import core.pages.ManageNetwork.NetworkInvitationsTab;
import core.pages.ManageNetwork.NetworkApplicationsTab;
import core.pages.ManageNetwork.NetworkDocumentsTab;
import core.pages.ManageNetwork.NetworkDetailsTab;
import core.pages.ManageNetwork.NetworkUsersTab;
import core.pages.Users.UserAdministrationPage;
import core.pages.AgencyCodes.AgencyCodesPage;
import core.pages.DealCodes.DealCodesPage;
import core.pages.ApiStatus.QuoteAPIStatusPage;
import core.pages.ProviderContactDetails.ProviderContactDetailsPage;
import core.pages.Reports.*;
import core.pages.Journey.*;
import core.pages.Journey.clientdata.*;
import core.pages.Journey.quotes.*;

public class PageFactoryManager {
	private static FlashMessage flashMessage;
	private static ConfirmationPopup confirmationPopup;
	private static HeaderBar headerBar;
    private static LoginPage loginPage;
	private static RegistrationCompanyDetailsPage registrationCompanyDetailsPage;
	private static RegistrationContactDetailsPage registrationContactDetailsPage;
	private static RegistrationCompanyAddressPage registrationCompanyAddressPage;
	private static RegistrationSubmitPage registrationSubmitPage;
	private static RegistrationThankYouPage registrationThankYouPage;
	private static DashboardPage dashboardPage;
	private static AddProviderPage addProviderPage;
	private static ManageProvidersPage manageProvidersPage;
	private static AddNetworkPage addNetworkPage;
	private static ManageNetworksPage manageNetworksPage;
	private static ManageOrganisationsPage manageOrganisationsPage;
	private static ManageLeadsPage manageLeadsPage;
	private static LeadDetailFlyout leadDetailFlyout;
	private static CommenceJourneyPopup commenceJourneyPopup;
	private static AddLeadPage addLeadPage;
	private static ManageClientsPage manageClientsPage;
	private static QuickQuoteApplicantForm quickQuoteApplicantForm;
	private static QuickQuoteProviderSection quickQuoteProviderSection;
	private static JourneysInProgressPage journeysInProgressPage;
	private static QuotesCompletedPage quoteCompletedPage;
	private static AllPoliciesPage allPoliciesPage;
	private static AwaitingTermsPage awaitingTermsPage;
	private static AwaitingAcceptancePage awaitingAcceptancePage;
	private static FailedToOnboardPage failedToOnboardPage;
	private static SystemSettingsPage systemSettingsPage;
	private static MyAccountDetailsTab myAccountDetailsTab;
	private static MyAccountSettingsTab myAccountSettingsTab;
	private static MyOrganisationDetailsTab myOrganisationDetailsTab;
	private static MyOrganisationClientJourneysTab myOrganisationClientJourneysTab;
	private static MyOrganisationUsersTab myOrganisationUsersTab;
	private static ProviderDetailsTab providerDetailsTab;
	private static ProviderUsersTab providerUsersTab;
	private static InviteOrganisationsPopup inviteOrganisationsPopup;
	private static NetworkMembersTab membersTab;
	private static NetworkInvitationsTab invitationsTab;
	private static NetworkApplicationsTab applicationsTab;
	private static NetworkDocumentsTab documentsTab;
	private static NetworkDetailsTab detailsTab;
	private static NetworkUsersTab usersTab;
	private static UserAdministrationPage userAdministrationPage;
	private static AgencyCodesPage agencyCodesPage;
	private static DealCodesPage dealCodesPage;
	private static QuoteAPIStatusPage quoteAPIStatusPage;
	private static ProviderContactDetailsPage providerContactDetailsPage;
	private static ReportsSalesPremiumsTab reportsSalesPremiumsTab;
	private static ReportsSalesPoliciesTab reportsSalesPoliciesTab;
	private static ReportsSalesProductsTab reportsSalesProductsTab;
	private static ReportQuotationAndConversionsTab reportQuotationAndConversionsTab;
	private static ReportsCommissionTab reportsCommissionTab;
	private static JourneyBasePage journeyBasePage;
	private static JourneyConsentPage journeyConsentPage;
	private static JourneyClientDetailsPage journeyClientDetailsPage;
	private static JourneyApplicantsPage journeyApplicantsPage;
	private static JourneyCurrentPolicyPage journeyCurrentPolicyPage;
	private static JourneyCurrentPolicyOptionsPage journeyCurrentPolicyOptionsPage;
	private static JourneyClaimsHistoryPage journeyClaimsHistoryPage;
	private static JourneyMedicalHistoryPage journeyMedicalHistoryPage;
	private static JourneyPatientTerminologyPage journeyPatientTerminologyPage;
	private static JourneyHospitalPreferencePage journeyHospitalPreferencePage;
	private static JourneyUnderwritingStylePage journeyUnderwritingStylePage;
	private static JourneyStartDateAndBudgetPage journeyStartDateAndBudgetPage;
	private static JourneyQuoteComparisonPage journeyQuoteComparisonPage;

	public static FlashMessage getFlashMessage(WebDriver driver) {
		return flashMessage == null ? new FlashMessage(driver) : flashMessage;
	}

	public static ConfirmationPopup getConfirmationPopup(WebDriver driver) {
		return confirmationPopup == null ? new ConfirmationPopup(driver) : confirmationPopup;
	}

	public static HeaderBar getHeaderBar(WebDriver driver){
		return headerBar == null ? new HeaderBar(driver) : headerBar;
	}

	public static LoginPage getLoginPage(WebDriver driver) {
		return loginPage == null ? new LoginPage(driver) : loginPage;
	}

	public static RegistrationCompanyDetailsPage getRegistrationCompanyDetailsPage(WebDriver driver) {
		return registrationCompanyDetailsPage == null ? new RegistrationCompanyDetailsPage(driver) : registrationCompanyDetailsPage;
	}

	public static RegistrationContactDetailsPage getRegistrationContactDetailsPage(WebDriver driver) {
		return registrationContactDetailsPage == null ? new RegistrationContactDetailsPage(driver) : registrationContactDetailsPage;
	}

	public static RegistrationCompanyAddressPage getRegistrationCompanyAddressPage(WebDriver driver) {
		return registrationCompanyAddressPage == null ? new RegistrationCompanyAddressPage(driver) : registrationCompanyAddressPage;
	}

	public static RegistrationSubmitPage getRegistrationSubmitPage (WebDriver driver){
		return registrationSubmitPage ==  null ? new RegistrationSubmitPage(driver) : registrationSubmitPage;
	}

	public static RegistrationThankYouPage getRegistrationThankYouPage (WebDriver driver){
		return registrationThankYouPage ==  null ? new RegistrationThankYouPage(driver) : registrationThankYouPage;
	}

	public static DashboardPage getDashboardPage(WebDriver driver) {
		return dashboardPage == null ? new DashboardPage(driver) : dashboardPage;
	}

	public static AddProviderPage getAddProviderPage(WebDriver driver) {
		return addProviderPage == null ? new AddProviderPage(driver) : addProviderPage;
	}

	public static ManageProvidersPage getManageProvidersPage(WebDriver driver) {
		return manageProvidersPage == null ? new ManageProvidersPage(driver) : manageProvidersPage;
	}

	public static AddNetworkPage getAddNetworkPage(WebDriver driver) {
		return addNetworkPage == null ? new AddNetworkPage(driver) : addNetworkPage;
	}

	public static ManageNetworksPage getManageNetworksPage(WebDriver driver) {
		return manageNetworksPage == null ? new ManageNetworksPage(driver) : manageNetworksPage;
	}

	public static ManageOrganisationsPage getManageOrganisationsPage(WebDriver driver){
		return manageOrganisationsPage == null ? new ManageOrganisationsPage(driver) : manageOrganisationsPage;
	}

	public static ManageLeadsPage getManageLeadsPage(WebDriver driver) {
		return manageLeadsPage == null ? new ManageLeadsPage(driver) : manageLeadsPage;
	}

	public static LeadDetailFlyout getLeadDetailFlyout(WebDriver driver) {
		return leadDetailFlyout == null ? new LeadDetailFlyout(driver) : leadDetailFlyout;
	}

	public static CommenceJourneyPopup getCommenceJourneyPopup(WebDriver driver) {
		return commenceJourneyPopup == null ? new CommenceJourneyPopup(driver) : commenceJourneyPopup;
	}

	public static AddLeadPage getAddLeadPage(WebDriver driver) {
		return addLeadPage == null ? new AddLeadPage(driver) : addLeadPage;
	}

	public static ManageClientsPage getManageClientsPage(WebDriver driver){
		return manageClientsPage == null ? new ManageClientsPage(driver) : manageClientsPage;
	}

	public static QuickQuoteApplicantForm getQuickQuoteApplicantForm(WebDriver driver) {
		return quickQuoteApplicantForm == null ? new QuickQuoteApplicantForm(driver) : quickQuoteApplicantForm;
	}

	public static QuickQuoteProviderSection getQuickQuoteProviderResults(WebDriver driver) {
		return quickQuoteProviderSection == null ? new QuickQuoteProviderSection(driver) : quickQuoteProviderSection;
	}

	public static JourneysInProgressPage getJourneysInProgressPage(WebDriver driver){
		return journeysInProgressPage == null ? new JourneysInProgressPage(driver) : journeysInProgressPage;
	}

	public static QuotesCompletedPage getQuotesCompletedPage(WebDriver driver){
		return quoteCompletedPage == null ? new QuotesCompletedPage(driver) : quoteCompletedPage;
	}

	public static AllPoliciesPage getPoliciesSoldPage(WebDriver driver){
		return allPoliciesPage == null ? new AllPoliciesPage(driver) : allPoliciesPage;
	}

	public static AwaitingTermsPage getAwaitingTermsPage(WebDriver driver){
		return awaitingTermsPage == null ? new AwaitingTermsPage(driver) : awaitingTermsPage;
	}

	public static AwaitingAcceptancePage getAwaitingAcceptancePage(WebDriver driver){
		return awaitingAcceptancePage == null ? new AwaitingAcceptancePage(driver) : awaitingAcceptancePage;
	}

	public static FailedToOnboardPage getFailedToOnboardPage(WebDriver driver){
		return failedToOnboardPage == null ? new FailedToOnboardPage(driver) : failedToOnboardPage;
	}

	public static SystemSettingsPage getSystemSettingsPage(WebDriver driver){
		return systemSettingsPage == null ? new SystemSettingsPage(driver) : systemSettingsPage;
	}

	public static MyAccountDetailsTab getMyAccountDetailTab(WebDriver driver){
		return myAccountDetailsTab == null ? new MyAccountDetailsTab(driver) : myAccountDetailsTab;
	}

	public static MyAccountSettingsTab getMyAccountSettingsTab(WebDriver driver){
		return myAccountSettingsTab == null ? new MyAccountSettingsTab(driver) : myAccountSettingsTab;
	}

	public static MyOrganisationDetailsTab getOrganisationDetailsTab(WebDriver driver){
		return myOrganisationDetailsTab == null ? new MyOrganisationDetailsTab(driver) : myOrganisationDetailsTab;
	}

	public static MyOrganisationClientJourneysTab getOrganisationClientJourneysTab(WebDriver driver){
		return myOrganisationClientJourneysTab == null ? new MyOrganisationClientJourneysTab(driver) : myOrganisationClientJourneysTab;
	}

	public static MyOrganisationUsersTab getOrganisationUsersTab(WebDriver driver){
		return myOrganisationUsersTab == null ? new MyOrganisationUsersTab(driver) : myOrganisationUsersTab;
	}

	public static ProviderDetailsTab getProviderDetailsTab(WebDriver driver){
		return providerDetailsTab == null ? new ProviderDetailsTab(driver) : providerDetailsTab;
	}

	public static ProviderUsersTab getProviderUsersTab(WebDriver driver){
		return providerUsersTab == null ? new ProviderUsersTab(driver) : providerUsersTab;
	}

	public static NetworkDetailsTab getNetworkDetailsTab(WebDriver driver){
		return detailsTab == null ? new NetworkDetailsTab(driver) : detailsTab;
	}

	public static InviteOrganisationsPopup getInviteOrganisationsPopup(WebDriver driver){
		return inviteOrganisationsPopup == null ? new InviteOrganisationsPopup(driver) : inviteOrganisationsPopup;
	}

	public static NetworkMembersTab getNetworkMembersTab(WebDriver driver){
		return membersTab == null ? new NetworkMembersTab(driver) : membersTab;
	}

	public static NetworkInvitationsTab getNetworkInvitationsTab(WebDriver driver){
		return invitationsTab == null ? new NetworkInvitationsTab(driver) : invitationsTab;
	}

	public static NetworkApplicationsTab getNetworkApplicationsTab(WebDriver driver){
		return applicationsTab == null ? new NetworkApplicationsTab(driver) : applicationsTab;
	}

	public static NetworkDocumentsTab getNetworkDocumentsTab(WebDriver driver){
		return documentsTab == null ? new NetworkDocumentsTab(driver) : documentsTab;
	}

	public static NetworkUsersTab getNetworkUsersTab(WebDriver driver){
		return usersTab == null ? new NetworkUsersTab(driver) : usersTab;
	}

	public static UserAdministrationPage getUserAdministrationPage(WebDriver driver){
		return userAdministrationPage == null ? new UserAdministrationPage(driver) : userAdministrationPage;
	}

	public static AgencyCodesPage getAgencyCodesPage(WebDriver driver){
		return agencyCodesPage == null ? new AgencyCodesPage(driver) : agencyCodesPage;
	}

	public static DealCodesPage getDealCodesPage(WebDriver driver){
		return dealCodesPage == null ? new DealCodesPage(driver) : dealCodesPage;
	}

	public static QuoteAPIStatusPage getQuoteAPIStatusPage(WebDriver driver){
		return quoteAPIStatusPage == null ? new QuoteAPIStatusPage(driver) : quoteAPIStatusPage;
	}

	public static ProviderContactDetailsPage getProviderContactDetailsPage(WebDriver driver){
		return providerContactDetailsPage == null ? new ProviderContactDetailsPage(driver) : providerContactDetailsPage;
	}

	public static ReportsSalesPremiumsTab getReportsSalesPremiumsTab(WebDriver driver){
		return reportsSalesPremiumsTab == null ? new ReportsSalesPremiumsTab(driver) : reportsSalesPremiumsTab;
	}

	public static ReportsSalesPoliciesTab getReportsSalesPoliciesTab(WebDriver driver){
		return reportsSalesPoliciesTab == null ? new ReportsSalesPoliciesTab(driver) : reportsSalesPoliciesTab;
	}

	public static ReportsSalesProductsTab getReportsSalesProductsTab(WebDriver driver){
		return reportsSalesProductsTab == null ? new ReportsSalesProductsTab(driver) : reportsSalesProductsTab;
	}

	public static ReportQuotationAndConversionsTab getReportQuotationAndConversionsTab(WebDriver driver){
		return reportQuotationAndConversionsTab == null ? new ReportQuotationAndConversionsTab(driver) : reportQuotationAndConversionsTab;
	}

	public static ReportsCommissionTab getReportsCommissionTab(WebDriver driver){
		return reportsCommissionTab == null ? new ReportsCommissionTab(driver) : reportsCommissionTab;
	}

	public static JourneyBasePage getPmiJourneyPage(WebDriver driver){
		return journeyBasePage == null ? new JourneyBasePage(driver) : journeyBasePage;
	}

	public static JourneyConsentPage getPmiJourneyConsentTab(WebDriver driver){
		return journeyConsentPage == null ? new JourneyConsentPage(driver) : journeyConsentPage;
	}

	public static JourneyClientDetailsPage getPmiJourneyClientDetailsTab(WebDriver driver){
		return journeyClientDetailsPage == null ? new JourneyClientDetailsPage(driver) : journeyClientDetailsPage;
	}

	public static JourneyApplicantsPage getPmiJourneyApplicantsTab(WebDriver driver){
		return journeyApplicantsPage == null ? new JourneyApplicantsPage(driver) : journeyApplicantsPage;
	}

	public static JourneyCurrentPolicyPage getPmiJourneyCurrentPolicyTab(WebDriver driver){
		return journeyCurrentPolicyPage == null ? new JourneyCurrentPolicyPage(driver) : journeyCurrentPolicyPage;
	}

	public static JourneyCurrentPolicyOptionsPage getPmiJourneyCurrentPolicyOptionsTab(WebDriver driver){
		return journeyCurrentPolicyOptionsPage == null ? new JourneyCurrentPolicyOptionsPage(driver) : journeyCurrentPolicyOptionsPage;
	}

	public static JourneyClaimsHistoryPage getPmiJourneyClaimsHistoryTab(WebDriver driver){
		return journeyClaimsHistoryPage == null ? new JourneyClaimsHistoryPage(driver) : journeyClaimsHistoryPage;
	}

	public static JourneyMedicalHistoryPage getPmiJourneyMedicalHistoryTab(WebDriver driver){
		return journeyMedicalHistoryPage == null ? new JourneyMedicalHistoryPage(driver) : journeyMedicalHistoryPage;
	}

	public static JourneyPatientTerminologyPage getPmiJourneyPatientTerminologyTab(WebDriver driver){
		return journeyPatientTerminologyPage == null ? new JourneyPatientTerminologyPage(driver) : journeyPatientTerminologyPage;
	}

	public static JourneyHospitalPreferencePage getPmiJourneyHospitalPreferenceTab(WebDriver driver){
		return journeyHospitalPreferencePage == null ? new JourneyHospitalPreferencePage(driver) : journeyHospitalPreferencePage;
	}

	public static JourneyUnderwritingStylePage getPmiJourneyUnderwritingStyleTab(WebDriver driver){
		return journeyUnderwritingStylePage == null ? new JourneyUnderwritingStylePage(driver) : journeyUnderwritingStylePage;
	}

	public static JourneyStartDateAndBudgetPage getPmiJourneyStartDateBudgetTab(WebDriver driver){
		return journeyStartDateAndBudgetPage == null ? new JourneyStartDateAndBudgetPage(driver) : journeyStartDateAndBudgetPage;
	}

	public static JourneyQuoteComparisonPage getPmiJourneyQuoteComparisonTab(WebDriver driver){
		return journeyQuoteComparisonPage == null ? new JourneyQuoteComparisonPage(driver) : journeyQuoteComparisonPage;
	}
}
