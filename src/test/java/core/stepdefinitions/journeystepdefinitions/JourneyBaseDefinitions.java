package core.stepdefinitions.journeystepdefinitions;

import core.context.TestContext;
import core.factory.PageFactoryManager;
import core.pages.Journey.*;
import core.utils.DateTimeUtils;
import core.utils.RandomUtils;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.List;

public class JourneyBaseDefinitions {
    private final TestContext context;
    private final JourneyBasePage journeyBasePage;

    public JourneyBaseDefinitions(TestContext context){
        this.context = context;
        journeyBasePage = PageFactoryManager.getPmiJourneyPage(context.driver);
    }

    @Then("I begin a new journey with {string} {string} {string} {string} {string} {string}")
    public void iBeginANewJourneyWith(String journeyDataFile, String underwritingStyle, String underwritingType, String provider, String product, String currentPolicyOption){
        context.clientJourneyContext.setJourneyDataFile(journeyDataFile);
        context.clientJourneyContext.setUnderwritingStyle(underwritingStyle);
        context.clientJourneyContext.setUnderwritingTypeShortName(underwritingType);
        context.clientJourneyContext.setUnderwritingTypeFullName(context.underwritingTypeName.getUnderwritingTypeName(underwritingType));
        context.clientJourneyContext.setProvider(provider);
        context.clientJourneyContext.setProduct(product);
        context.clientJourneyContext.setCurrentPolicy(currentPolicyOption);

        context.clientJourneyContext.setPrimaryFirstName(RandomUtils.getRandomFirstName(context.getClientJourney().getPrimaryGenderAtBirth()));
        context.clientJourneyContext.setPrimaryLastName(RandomUtils.getRandomLastName());
        context.clientJourneyContext.setPrimaryMiddleName(RandomUtils.getRandomMiddleName());
        context.clientJourneyContext.setPrimaryEmailAddress(                        //email with last name & timestamp ddMMyyyyHHmmss
                context.clientJourneyContext.getPrimaryLastName().toLowerCase().replace("'","")+DateTimeUtils.getStringCurrentDate("ddMMyyyyHHmmss")+"@test.com");
        context.clientJourneyContext.setPrimaryApplicantName(context.clientJourneyContext.getPrimaryFirstName()+" "+context.clientJourneyContext.getPrimaryLastName());
        System.out.println("primary name: "+context.clientJourneyContext.getPrimaryFirstName()+" "+context.clientJourneyContext.getPrimaryLastName());
        context.clientJourneyContext.setAllApplicantsName(new ArrayList<>(List.of(context.clientJourneyContext.getPrimaryApplicantName())));
        if (StringArrayUtils.isBlankString(context.clientJourneyContext.getPrimaryMiddleName())){
            context.clientJourneyContext.setPrimaryApplicantFullName(context.clientJourneyContext.getPrimaryFirstName()+" "+context.clientJourneyContext.getPrimaryLastName());
        } else {
            context.clientJourneyContext.setPrimaryApplicantFullName(context.clientJourneyContext.getPrimaryFirstName()+" "+context.clientJourneyContext.getPrimaryMiddleName()+" "+context.clientJourneyContext.getPrimaryLastName());
        }
    }

    @Then("I get Reference ID of the journey")
    public void iGetReferenceIDOfTheJourney() {
        context.clientJourneyContext.setQuoteReferenceID(journeyBasePage.getPMIJourneyQuoteReferenceID());
        System.out.println("Quote Ref ID: "+journeyBasePage.getPMIJourneyQuoteReferenceID());
        context.clientJourneyContext.createJourneySuccessful = true;
    }

    @And("I click on Save and Continue button")
    public void iClickOnSaveAndContinueButton() {
        journeyBasePage.clickSaveAndContinueButton();
    }

    @And("I click on Previous button")
    public void iClickOnPreviousButton() {
        journeyBasePage.clickPreviousButton();
    }

    @And("I back to 4c platform - Client journey tab")
    public void iBackTo4cPlatformClientJourneyTab() {
        journeyBasePage.switchToTab(context.platform4cWindow);
    }
}