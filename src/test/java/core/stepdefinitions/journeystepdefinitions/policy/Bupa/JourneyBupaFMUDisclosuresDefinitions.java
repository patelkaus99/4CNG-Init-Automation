package core.stepdefinitions.journeystepdefinitions.policy.Bupa;

import core.context.TestContext;
import core.pages.Journey.Bupa.JourneyBupaFMUDisclosuresPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class JourneyBupaFMUDisclosuresDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBupaFMUDisclosuresPage journeyBupaFMUDisclosuresPage;

    public JourneyBupaFMUDisclosuresDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBupaFMUDisclosuresPage = new JourneyBupaFMUDisclosuresPage(context.driver);
    }

    @Then("I should see Bupa FMU Disclosures page without any error")
    public void iShouldSeeBupaFMUDisclosuresPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaFMUDisclosuresPage.isBupaFMUDisclosuresPageDisplayed(),
                "Bupa FMU Disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa FMU Disclosures] Error message is displayed when navigating to page");
    }

    @Then("I should see Bupa FMU Disclosures page and all elements displayed without any error")
    public void iShouldSeeBupaFMUDisclosuresPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyBupaFMUDisclosuresPage.isBupaFMUDisclosuresPageDisplayed(),
                "Bupa FMU Disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Bupa FMU Disclosures] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getBupaFMUDisclosuresNoteIntroducedText(),
                "Obtaining medical reports from a GP\n" +
                        "For any of the medical conditions or symptoms listed in questions 1 to 20 please indicate if:\n" +
                        "You or anyone to be covered on your membership has seen a GP or other healthcare professional within the last two years.\n" +
                        "You or anyone to be covered on your membership has been admitted to hospital, had an operation OR any investigations (for example scan, X-ray, blood test, " +
                        "biopsy) within the last seven years.",
                "[Bupa FMU Disclosures] Bupa FMU Disclosures introduced text is displayed with ERROR");
    }

    @And("I answer all questions on Bupa FMU Disclosures page")
    public void iAnswerAllQuestionsOnBupaFMUDisclosuresPage() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        List<String> questions = Arrays.asList("heartConditions", "glandularDisorders", "breathingOrRespiratoryDisorders", "earsNoseThroatOrEye",
                "stomachIntestinesLiverGallbladder", "cancerTumours", "skinProblems", "brainOrNervousSystemDisorders", "muscleOrSkeletalProblems",
                "urinaryProblems", "bloodDisorders", "reproductiveSystem", "dentalProblems", "allergies", "psychologicalDisorders", "undiagnosedSymptoms",
                "takingAnyMedicines", "beCoveredHealthProblems", "historyOfJointReplacementsHeartConditionsStrokes", "otherHealthProblemsNotBeenPrompted");

        for (String question : questions) {
            //Answer each question:
            if (!data.get(question).isEmpty()){
                journeyBupaFMUDisclosuresPage.selectOptionOfToggleQuestion(question,"Yes");
                for (HashMap<String,String> note : data.get(question)){
                    journeyBupaFMUDisclosuresPage.addDisclosureNote(context,note);
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                    flashMessage.clickCloseSuccessMsgButton();
                }
            } else {
                journeyBupaFMUDisclosuresPage.selectOptionOfToggleQuestion(question,"No");
            }
        }
    }

    @And("I answer all questions on Bupa FMU Disclosures page and verify the answer displayed without any error")
    public void iAnswerAllQuestionsOnBupaFMUDisclosuresPageAndVerifyAnswerDisplayedWithoutAnyError() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        List<String> questions = Arrays.asList("heartConditions", "glandularDisorders", "breathingOrRespiratoryDisorders", "earsNoseThroatOrEye",
                "stomachIntestinesLiverGallbladder", "cancerTumours", "skinProblems", "brainOrNervousSystemDisorders", "muscleOrSkeletalProblems",
                "urinaryProblems", "bloodDisorders", "reproductiveSystem", "dentalProblems", "allergies", "psychologicalDisorders", "undiagnosedSymptoms",
                "takingAnyMedicines", "beCoveredHealthProblems", "historyOfJointReplacementsHeartConditionsStrokes", "otherHealthProblemsNotBeenPrompted");

        for (String question : questions) {
            //Answer each question:
            if (!data.get(question).isEmpty()) {
                journeyBupaFMUDisclosuresPage.selectOptionOfToggleQuestion(question, "Yes");
                for (HashMap<String, String> note : data.get(question)) {
                    journeyBupaFMUDisclosuresPage.addDisclosureNote(context, note);
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                    flashMessage.clickCloseSuccessMsgButton();

                    //Verify note result:
                    journeyBupaFMUDisclosuresPage.sleep(1500);
                    if (note.get("noteMember").equalsIgnoreCase("primary")) {
                        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getPrimaryApplicantName(),
                                "[Bupa FMU Disclosures] Member name of added note is displayed with ERROR");
                    } else if (note.get("noteMember").equalsIgnoreCase("partner")) {
                        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getPartnerApplicantName(),
                                "[Bupa FMU Disclosures] Member name of added note is displayed with ERROR");
                    } else if (note.get("noteMember").toLowerCase().contains("dependant")) {
                        int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember"), " ").get(1));
                        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getMemberNameOfNoteResult(question), context.clientJourneyContext.getDependantApplicantName(i - 1),
                                "[Bupa FMU Disclosures] Member name of added note is displayed with ERROR");
                    }
                    journeyBupaFMUDisclosuresPage.clickExtendNoteResultButton(question);
                    context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getMedicalProblemDescriptionNoteResult(question), note.get("noteMedicalProblem"),
                            "[Bupa FMU Disclosures] Medical problem description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getDateOfSymptomsBeganNoteResult(question), note.get("noteDateOfSymptomsBegan"),
                            "[Bupa FMU Disclosures] Date of symptoms began of added note is displayed with ERROR");
                    if (!StringArrayUtils.isBlankString(note.get("noteDateOfSymptomsEnded"))) {
                        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getDateOfSymptomsEndedNoteResult(question), note.get("noteDateOfSymptomsEnded"),
                                "[Bupa FMU Disclosures] Date of symptoms ended of added note is displayed with ERROR");
                    } else {
                        context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getDateOfSymptomsEndedNoteResult(question), "-",
                                "[Bupa FMU Disclosures] Date of symptoms ended of added note is displayed with ERROR");
                    }
                    context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getTreatmentNoteResult(question), note.get("noteTreatment"),
                            "[Bupa FMU Disclosures] Treatment of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getCurrentStateOfConditionNoteResult(question), note.get("noteCurrentStateOfCondition"),
                            "[Bupa FMU Disclosures] Current state of condition of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyBupaFMUDisclosuresPage.getNumberOfConsultsLast2YearsNoteResult(question), note.get("noteNumberOfConsults"),
                            "[Bupa FMU Disclosures] Number of consults last 2 years of added note is displayed with ERROR");
                }
            } else {
                journeyBupaFMUDisclosuresPage.selectOptionOfToggleQuestion(question, "No");
            }
        }
    }
}
