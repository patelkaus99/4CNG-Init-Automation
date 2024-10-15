package core.stepdefinitions.journeystepdefinitions.policy.Exeter;

import core.context.TestContext;
import core.pages.Journey.Exeter.JourneyNewExeterQuestionsPage;
import core.pages.Journey.Exeter.JourneySwitchExeterQuestionsPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyExeterQuestionsDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyNewExeterQuestionsPage journeyNewExeterQuestionsPage;
    private final JourneySwitchExeterQuestionsPage journeySwitchExeterQuestionsPage;

    public JourneyExeterQuestionsDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyNewExeterQuestionsPage = new JourneyNewExeterQuestionsPage(context.driver);
        journeySwitchExeterQuestionsPage = new JourneySwitchExeterQuestionsPage(context.driver);
    }

    @Then("I should see Exeter Questions page without any error")
    public void iShouldSeeExeterQuestionsPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyNewExeterQuestionsPage.isExeterQuestionsPageDisplayed(),
                "Exeter Questions page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "Error message is displayed");
    }

    @And("I answer all questions on Exeter Questions page")
    public void iAnswerAllQuestionsOnExeterQuestionsPage() {
        //Verify that primary is excluded or not:
        if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getPrimaryApplicantName())){
            journeyNewExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getPrimaryApplicantName());
            journeyNewExeterQuestionsPage.answerExeterQuestionsOfPrimary(context);
            //Verify:
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                    "Flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertTrue(journeyNewExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getPrimaryApplicantName()),
                    "Answer Exeter questions for Primary applicant fail.");
        }
        if (!context.getClientJourney().getPartner().isEmpty()){
            //Verify that partner is excluded or not:
            if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getPartnerApplicantName())){
                journeyNewExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getPartnerApplicantName());
                journeyNewExeterQuestionsPage.answerExeterQuestionsOfPartner(context);
                //Verify:
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                        "Flash message is displayed with ERROR");
                flashMessage.clickCloseSuccessMsgButton();
                context.softAssertion.assertTrue(journeyNewExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getPartnerApplicantName()),
                            "Answer Exeter questions for Partner applicant fail.");
            }
        }
        if (!context.getClientJourney().getDependant().isEmpty()){
            for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                //Verify that dependant is excluded or not:
                if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getDependantApplicantName(i))){
                    journeyNewExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getDependantApplicantName(i));
                    journeyNewExeterQuestionsPage.answerExeterQuestionsOfDependant(context,i);
                    //Verify:
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                            "Flash message is displayed with ERROR");
                    flashMessage.clickCloseSuccessMsgButton();
                    context.softAssertion.assertTrue(journeyNewExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getDependantApplicantName(i)),
                        "Answer Exeter questions for Dependant applicant fail.");
                }
            }
        }
    }

    @And("I answer all questions on switch Exeter Questions page")
    public void iAnswerAllQuestionsOnSwitchExeterQuestionsPage() {
        //Verify that primary is excluded or not:
        if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getPrimaryApplicantName())){
            journeySwitchExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getPrimaryApplicantName());
            journeySwitchExeterQuestionsPage.answerExeterQuestionsOfPrimary(context);
            //Verify:
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                    "Flash message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertTrue(journeySwitchExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getPrimaryApplicantName()),
                    "Answer Exeter questions for Primary applicant fail.");
        }
        if (!context.getClientJourney().getPartner().isEmpty()){
            //Verify that partner is excluded or not:
            if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getPartnerApplicantName())){
                journeySwitchExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getPartnerApplicantName());
                journeySwitchExeterQuestionsPage.answerExeterQuestionsOfPartner(context);
                //Verify:
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                        "Flash message is displayed with ERROR");
                flashMessage.clickCloseSuccessMsgButton();
                context.softAssertion.assertTrue(journeySwitchExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getPartnerApplicantName()),
                        "Answer Exeter questions for Partner applicant fail.");
            }
        }
        if (!context.getClientJourney().getDependant().isEmpty()){
            for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                //Verify that dependant is excluded or not:
                if(context.clientJourneyContext.getAllApplicantsName().contains(context.clientJourneyContext.getDependantApplicantName(i))){
                    journeySwitchExeterQuestionsPage.clickOnAnswerButtonOfApplicantRow(context.clientJourneyContext.getDependantApplicantName(i));
                    journeySwitchExeterQuestionsPage.answerExeterQuestionsOfDependant(context,i);
                    //Verify:
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Answers successfully updated",
                            "Flash message is displayed with ERROR");
                    flashMessage.clickCloseSuccessMsgButton();
                    context.softAssertion.assertTrue(journeySwitchExeterQuestionsPage.isUnderwritingCompletedTextDisplayedInApplicantRow(context.clientJourneyContext.getDependantApplicantName(i)),
                            "Answer Exeter questions for Dependant applicant fail.");
                }
            }
        }
    }
}
