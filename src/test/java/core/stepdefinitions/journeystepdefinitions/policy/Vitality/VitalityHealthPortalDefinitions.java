package core.stepdefinitions.journeystepdefinitions.policy.Vitality;

import core.context.TestContext;
import core.pages.Journey.Vitality.VitalityHealthPortalPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class VitalityHealthPortalDefinitions {
    private final TestContext context;
    private final VitalityHealthPortalPage vitalityHealthPortalPage;

    public VitalityHealthPortalDefinitions(TestContext context){
        this.context = context;
        vitalityHealthPortalPage = new VitalityHealthPortalPage(context.driver);
    }

    @Then("I should be redirected to the VitalityHealth portal")
    public void iShouldBeRedirectedToTheVitalityHealthPortal() {
        vitalityHealthPortalPage.switchToNextTab(context.numberOfCurrentTab+1);
        context.softAssertion.assertTrue(vitalityHealthPortalPage.isVitalityPortalLinkCorrect(),
                "Go to wrong Vitality portal link.");
        System.out.println("Current Url: "+vitalityHealthPortalPage.getCurrentUrl());
    }

    @And("I should see VitalityHealth Login page without any error")
    public void iShouldSeeVitalityHealthLoginPageWithoutAnyError() {
        context.softAssertion.assertTrue(vitalityHealthPortalPage.isVitalityHealthPortalLoginPageDisplayed(), "VitalityHealth portal - Login page is displayed with ERROR");
    }
}
