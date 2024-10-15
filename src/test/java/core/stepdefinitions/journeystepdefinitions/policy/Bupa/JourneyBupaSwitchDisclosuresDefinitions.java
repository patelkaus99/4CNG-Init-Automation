package core.stepdefinitions.journeystepdefinitions.policy.Bupa;

import core.context.TestContext;
import core.pages.Journey.Bupa.JourneyBupaSwitchDisclosuresPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class JourneyBupaSwitchDisclosuresDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBupaSwitchDisclosuresPage journeyBupaSwitchDisclosuresPage;

    public JourneyBupaSwitchDisclosuresDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBupaSwitchDisclosuresPage = new JourneyBupaSwitchDisclosuresPage(context.driver);
    }

    @Then("I should see Bupa Switch disclosures page without any error")
    public void iShouldSeeBupaSwitchDisclosuresPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaSwitchDisclosuresPage.isBupaSwitchDisclosuresPageDisplayed(),
                "Switch disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa Switch Disclosures] Error message is displayed when navigating to page");
    }

    @Then("I should see Bupa Switch disclosures page and all elements displayed without any error")
    public void iShouldSeeBupaSwitchDisclosuresPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaSwitchDisclosuresPage.isBupaSwitchDisclosuresPageDisplayed(),
                "Switch disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa Switch Disclosures] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getBupaSwitchDisclosuresNoteIntroducedText(),
                "Answering Yes to any questions above may result in exclusions being applied to the policy, if your client would like information on what will be covered before they buy, please call us on 0345 600 0850.",
                "[Bupa Switch Disclosures] Bupa Switch Disclosures introduced text is displayed with ERROR");
    }

    @And("I click on No button to all questions on Bupa Switch disclosures page")
    public void iClickOnNoButtonToAllQuestionsOnBupaSwitchDisclosuresPage() {
        journeyBupaSwitchDisclosuresPage.selectOptionOfApplicantBeingCoveredCancerQuestion("No");
        journeyBupaSwitchDisclosuresPage.selectOptionOfApplicantHadHeartOrCirculatoryQuestion("No");
        journeyBupaSwitchDisclosuresPage.selectOptionOfApplicantHadArthriticConditionsQuestion("No");
        journeyBupaSwitchDisclosuresPage.selectOptionOfApplicantsHaveAnyInvestigationsTreatmentOrSurgeryQuestion("No");
    }

    @And("I answer all questions on Bupa Switch disclosures page")
    public void iAnswerAllQuestionsOnBupaSwitchDisclosuresPage() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        List<String> questions = Arrays.asList("beingCoveredCancer", "hadHeartOrCirculatory", "hadArthriticConditionsOrJointReplacements", "haveAnyInvestigationsTreatment");

        for (String question : questions) {
            //Answer each question:
            if (!data.get(question).isEmpty()){
                journeyBupaSwitchDisclosuresPage.selectOptionOfToggleQuestion(question,"Yes");
                for (HashMap<String,String> note : data.get(question)){
                    journeyBupaSwitchDisclosuresPage.addDisclosureNote(context, note);
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                    flashMessage.clickCloseSuccessMsgButton();
                }
            } else {
                journeyBupaSwitchDisclosuresPage.selectOptionOfToggleQuestion(question,"No");
            }
        }
    }

    @And("I answer all questions on Bupa Switch disclosures page and verify the answer displayed without any error")
    public void iAnswerAllQuestionsOnBupaSwitchDisclosuresPageAndVerifyAnswerDisplayedWithoutAnyError() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        List<String> questions = Arrays.asList("beingCoveredCancer", "hadHeartOrCirculatory", "hadArthriticConditionsOrJointReplacements", "haveAnyInvestigationsTreatment");

        for (String question : questions) {
            //Answer each question:
            if (!data.get(question).isEmpty()) {
                journeyBupaSwitchDisclosuresPage.selectOptionOfToggleQuestion(question, "Yes");
                for (HashMap<String, String> note : data.get(question)) {
                    journeyBupaSwitchDisclosuresPage.addDisclosureNote(context, note);
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                    flashMessage.clickCloseSuccessMsgButton();

                    //Verify note result:
                    journeyBupaSwitchDisclosuresPage.sleep(1500);
                    if (note.get("noteMember").equalsIgnoreCase("primary")) {
                        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getPrimaryApplicantName(),
                                "[Bupa Switch Disclosures] Member name of added note is displayed with ERROR");
                    } else if (note.get("noteMember").equalsIgnoreCase("partner")) {
                        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getPartnerApplicantName(),
                                "[Bupa Switch Disclosures] Member name of added note is displayed with ERROR");
                    } else if (note.get("noteMember").toLowerCase().contains("dependant")) {
                        int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember"), " ").get(1));
                        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getDependantApplicantName(i - 1),
                                "[Bupa Switch Disclosures] Member name of added note is displayed with ERROR");
                    }
                    journeyBupaSwitchDisclosuresPage.clickExtendNoteResultButton(question);
                    context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getMedicalProblemDescriptionNoteResult(question), note.get("noteMedicalProblem"),
                            "[Bupa Switch Disclosures] Medical problem description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getDateOfSymptomsBeganNoteResult(question), note.get("noteDateOfSymptomsBegan"),
                            "[Bupa Switch Disclosures] Date of symptoms began of added note is displayed with ERROR");
                    if (!StringArrayUtils.isBlankString(note.get("noteDateOfSymptomsEnded"))) {
                        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getDateOfSymptomsEndedNoteResult(question), note.get("noteDateOfSymptomsEnded"),
                                "[Bupa Switch Disclosures] Date of symptoms ended of added note is displayed with ERROR");
                    } else {
                        context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getDateOfSymptomsEndedNoteResult(question), "-",
                                "[Bupa Switch Disclosures] Date of symptoms ended of added note is displayed with ERROR");
                    }
                    context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getTreatmentNoteResult(question), note.get("noteTreatment"),
                            "[Bupa Switch Disclosures] Treatment of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getCurrentStateOfConditionNoteResult(question), note.get("noteCurrentStateOfCondition"),
                            "[Bupa Switch Disclosures] Current state of condition of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaSwitchDisclosuresPage.getNumberOfConsultsLast2YearsNoteResult(question), note.get("noteNumberOfConsults"),
                            "[Bupa Switch Disclosures] Number of consults last 2 years of added note is displayed with ERROR");
                }
            } else {
                journeyBupaSwitchDisclosuresPage.selectOptionOfToggleQuestion(question, "No");
            }
        }
    }
}
