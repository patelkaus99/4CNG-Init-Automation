package core.pages.Dashboard;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

	private final By dashboardPageHeading = By.xpath("//h1[@data-testid='dashboard_heading']");

	/** -------------- Manage Providers buttons ------------------ **/
	private final By addProviderButton = By.xpath("//h3[text()='Add provider']/parent::a");

	private final By manageProvidersButton = By.xpath("//h3[text()='Manage providers']/parent::a");

	/** -------------- Manage Networks buttons ------------------ **/
	private final By addNetworkButton = By.xpath("//h3[text()='Add network']/parent::a");

	private final By manageNetworksButton = By.xpath("//h3[text()='Manage networks']/parent::a");

	/** -------------- Manage Organisation buttons ------------------ **/
	private final By manageOrganisationsButton = By.xpath("//h3[text()='Manage organisations']/parent::a");

	/** --------------Network manage Organisations buttons ------------------ **/
	private final By sendInvitationButton = By.xpath("//h3[text()='Send invitation']/parent::a");

	private final By activeOrganisationsButton = By.xpath("//h3[text()='Active organisations']/parent::a");

	private final By pendingInvitationsButton = By.xpath("//h3[text()='Pending invitations']/parent::a");

	private final By pendingApplicationsButton = By.xpath("//h3[text()='Pending applications']/parent::a");

	/** -------------- Manage Leads/Clients buttons ------------------ **/
	private final By createNewLeadButton = By.xpath("//h3[text()='Create new lead']/parent::a");

	private final By manageLeadsButton = By.xpath("//h3[text()='Manage leads']/parent::a");

	private final By manageClientsButton = By.xpath("//h3[text()='Manage clients']/parent::a");

	/** -------------- Quotes/Journeys buttons ------------------ **/
	private final By quickQuoteButton = By.xpath("//h3[text()='Quick Quote']/parent::a");

	private final By journeysInProgressButton = By.xpath("//h3[text()='Journeys in progress']/parent::a");

	private final By quotesCompletedButton = By.xpath("//h3[text()='Quotes completed']/parent::a");

	private final By quickQuoteLogButton = By.xpath("//h3[text()='Quick Quote log']/parent::a");

	/** -------------- Policies buttons ------------------ **/
	private final By allPoliciesButton = By.xpath("(//h3[text()='All policies']/parent::a)[1]");

	private final By awaitingTermsButton = By.xpath("//h3[text()='Awaiting terms']/parent::a");

	private final By awaitingAcceptanceButton = By.xpath("//h3[text()='Awaiting acceptance']/parent::a");

	private final By failedToOnboardButton = By.xpath("//h3[text()='Failed to onboard']/parent::a");

	/** --------------Admin buttons ------------------ **/
	private final By systemSettingsButton = By.xpath("//h3[text()='System settings']/parent::a");

	private final By myAccountButton = By.xpath("//h3[text()='My account']/parent::a");

	private final By manageMySettingsButton = By.xpath("//h3[text()='Manage my settings']/parent::a");

	private final By manageMyOrganisationButton = By.xpath("//h3[text()='Manage my organisation']/parent::a");

	private final By manageProviderButton = By.xpath("//h3[text()='Manage provider']/parent::a");

	private final By manageNetworkButton = By.xpath("//h3[text()='Manage network']/parent::a");

	private final By userAdministrationButton = By.xpath("//h3[text()='User administration']/parent::a");

	private final By agencyCodesButton = By.xpath("//h3[text()='Agency codes']/parent::a");

	private final By documentsButton = By.xpath("//h3[text()='Documents']/parent::a");

	private final By commissionRatesButton = By.xpath("//h3[text()='Commission rates']/parent::a");

	private final By quoteAPIStatusButton = By.xpath("//h3[text()='Quote API Status']/parent::a");

	private final By providerContactDetailsButton = By.xpath("//h3[text()='Provider contact details']/parent::a");

	/** --------------Report buttons ------------------ **/
	private final By reportsButton = By.xpath("//h3[text()='Reports']/parent::a");

	private final By salesPremiumButton = By.xpath("//h3[text()='Sales premium']/parent::a");

	private final By allPoliciesReportButton = By.xpath("(//h3[text()='All policies']/parent::a)[2]");

	private final By salesByProductButton = By.xpath("//h3[text()='Sales by product']/parent::a");

	public DashboardPage(WebDriver driver) {
		super(driver);
	}

	/*********************************************************************************
	 '  Function Name:    getDashboardPageHeading
	 '  Purpose:		  get Dashboard page's header displayed on UI
	 '  Returns: 		  Dashboard page's header on UI
	 '  Updated History:
	/*********************************************************************************/
	public String getDashboardPageHeading() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		return getElementText(dashboardPageHeading);
	}

	/*********************************************************************************
	 '  Function Name:    clickAddProviderButton
	 '  Purpose:		  click on Add Provider Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAddProviderButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(addProviderButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageProvidersButton
	 '  Purpose:		  click on Manage Providers Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageProvidersButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageProvidersButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickAddNetworkButton
	 '  Purpose:		  click on Add Network Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAddNetworkButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(addNetworkButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageNetworksButton
	 '  Purpose:		  click on Manage Networks Button
	 '  Updated History:/*********************************************************************************/
	public DashboardPage clickManageNetworksButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageNetworksButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageOrganisationsButton
	 '  Purpose:		  click on Manage Organisations Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageOrganisationsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageOrganisationsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSendInvitationButton
	 '  Purpose:		  click on Send Invitation Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickSendInvitationButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(sendInvitationButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickActiveOrganisationsButton
	 '  Purpose:		  click on Active Organisations Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickActiveOrganisationsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(activeOrganisationsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickPendingInvitationsButton
	 '  Purpose:		  click on Pending Invitations Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickPendingInvitationsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(pendingInvitationsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickPendingApplicationsButton
	 '  Purpose:		  click on Pending Applications Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickPendingApplicationsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(pendingApplicationsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickCreateNewLeadButton
	 '  Purpose:		  click on Create New Lead Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickCreateNewLeadButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(createNewLeadButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageLeadsButton
	 '  Purpose:		  click on Manage Leads Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageLeadsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageLeadsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageClientsButton
	 '  Purpose:		  click on Manage Clients Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageClientsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageClientsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickQuickQuoteButton
	 '  Purpose:		  click on Quick Quote Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickQuickQuoteButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(quickQuoteButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickJourneysInProgressButton
	 '  Purpose:		  click on Journeys In Progress Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickJourneysInProgressButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(journeysInProgressButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickQuotesCompletedButton
	 '  Purpose:		  click on Quotes Completed Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickQuotesCompletedButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(quotesCompletedButton);
		return this;
	}


	/*********************************************************************************
	 '  Function Name:    clickQuickQuoteLogButton
	 '  Purpose:		  click on Quick Quote log Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickQuickQuoteLogButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(quickQuoteLogButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickAllPoliciesButton
	 '  Purpose:		  click on All Policies Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAllPoliciesButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(allPoliciesButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickAwaitingTermsButton
	 '  Purpose:		  click on Awaiting Terms Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAwaitingTermsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(awaitingTermsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickAwaitingAcceptanceButton
	 '  Purpose:		  click on Awaiting Acceptance Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAwaitingAcceptanceButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(awaitingAcceptanceButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickFailedToOnboardButton
	 '  Purpose:		  click on Failed To Onboard Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickFailedToOnboardButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(failedToOnboardButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSystemSettingsButton
	 '  Purpose:		  click on System Settings Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickSystemSettingsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(systemSettingsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickMyAccountButton
	 '  Purpose:		  click on My Account Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickMyAccountButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(myAccountButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageMySettingsButton
	 '  Purpose:		  click on Manage My Settings Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageMySettingsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageMySettingsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageMyOrganisationButton
	 '  Purpose:		  click on Manage My Organisation Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageMyOrganisationButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageMyOrganisationButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageProviderButton
	 '  Purpose:		  click on Manage Provider Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageProviderButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageProviderButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickManageNetworkButton
	 '  Purpose:		  click on Manage Network Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickManageNetworkButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(manageNetworkButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickUserAdministrationButton
	 '  Purpose:		  click on User Administration Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickUserAdministrationButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(userAdministrationButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickAgencyCodesButton
	 '  Purpose:		  click on Agency Codes Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAgencyCodesButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(agencyCodesButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickDocumentsButton
	 '  Purpose:		  click on Documents Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickDocumentsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(documentsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickCommissionRatesButton
	 '  Purpose:		  click on Commission Rates Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickCommissionRatesButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(commissionRatesButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickQuoteAPIStatusButton
	 '  Purpose:		  click on Quote API Status Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickQuoteAPIStatusButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(quoteAPIStatusButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickProviderContactDetailsButton
	 '  Purpose:		  click on Provider Contact Details Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickProviderContactDetailsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(providerContactDetailsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickReportsButton
	 '  Purpose:		  click on Reports Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickReportsButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(reportsButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSalesPremiumButton
	 '  Purpose:		  click on Sales Premium Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickSalesPremiumButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(salesPremiumButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickPoliciesSoldReportButton
	 '  Purpose:		  click on Policies Sold Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickAllPoliciesReportButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(allPoliciesReportButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickSalesByProductButton
	 '  Purpose:		  click on Sales By Product Button
	 '  Updated History:
	/*********************************************************************************/
	public DashboardPage clickSalesByProductButton() {
		waitForVisibilityOfElementLocated(dashboardPageHeading);
		doubleClick(salesByProductButton);
		return this;
	}
}