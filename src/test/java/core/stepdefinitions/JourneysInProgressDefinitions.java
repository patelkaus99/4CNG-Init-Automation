package core.stepdefinitions;

import core.context.TestContext;
import core.pages.JourneysInProgress.JourneysInProgressFlyout;
import core.pages.JourneysInProgress.JourneysInProgressPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;

public class JourneysInProgressDefinitions {
    private final TestContext context;
    public final JourneysInProgressPage journeysInProgressPage;
    public final JourneysInProgressFlyout journeysInProgressFlyout;
    public final FlashMessage flashMessage;

    public JourneysInProgressDefinitions(TestContext context){
        this.context = context;
        journeysInProgressPage = new JourneysInProgressPage(context.driver);
        journeysInProgressFlyout = new JourneysInProgressFlyout(context.driver);
        flashMessage = new FlashMessage(context.driver);
    }

    @And("I click on meat ball icon at the row of journey of client")
    public void iClickOnMeatBallIconAtTheRowOfJourneyOfClient() {
        journeysInProgressPage.clickOnShowSimulatedPoliciesCheckbox();
        journeysInProgressPage.clickMeatBallIconAtTheRowOfJourneyOfClient(context.clientJourneyContext.getQuoteReferenceID());
    }

    @And("I click on Resume Journey button on Journey in progress flyout panel")
    public void iClickOnAcceptButtonOnFlyoutPanel() {
        journeysInProgressFlyout.clickResumeJourneyButton();
    }
}