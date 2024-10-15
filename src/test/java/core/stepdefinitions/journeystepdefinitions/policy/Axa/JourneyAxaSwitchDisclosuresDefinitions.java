package core.stepdefinitions.journeystepdefinitions.policy.Axa;

import core.context.TestContext;
import core.pages.Journey.Axa.JourneyAxaSwitchDisclosuresPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.HashMap;
import java.util.List;

public class JourneyAxaSwitchDisclosuresDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAxaSwitchDisclosuresPage journeyAxaSwitchDisclosuresPage;

    public JourneyAxaSwitchDisclosuresDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAxaSwitchDisclosuresPage = new JourneyAxaSwitchDisclosuresPage(context.driver);
    }

    @Then("I should see Axa Switch disclosures page without any error")
    public void iShouldSeeAxaSwitchDisclosuresPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAxaSwitchDisclosuresPage.isAxaSwitchDisclosuresPageDisplayed(context),
                "Switch disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Axa Switch Disclosures] Error message is displayed when navigating to page");
    }

    @And("I click on No button to all questions on Axa Switch disclosures page")
    public void iClickOnNoButtonToAllQuestionsOnAxaSwitchDisclosuresPage() {
        journeyAxaSwitchDisclosuresPage.selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion("No");
        journeyAxaSwitchDisclosuresPage.selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion("No");
    }

    @And("I answer all questions on Axa Switch disclosures page")
    public void iAnswerAllQuestionsOnAxaSwitchDisclosuresPage() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();

        if (!data.get("hadTreatmentInHospitalOrConsultedSpecialist").isEmpty()){
            journeyAxaSwitchDisclosuresPage.selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadTreatmentInHospitalOrConsultedSpecialist")){
                journeyAxaSwitchDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAxaSwitchDisclosuresPage.selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion("No");
        }

        if (!data.get("haveAnyTreatmentConsultationPlanned").isEmpty()){
            journeyAxaSwitchDisclosuresPage.selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion("Yes");
            for (HashMap<String,String> note : data.get("haveAnyTreatmentConsultationPlanned")){
                journeyAxaSwitchDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAxaSwitchDisclosuresPage.selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion("No");
        }
    }

    @And("I answer all questions on Axa Switch disclosures page and verify the added note displayed without any error")
    public void iAnswerAllQuestionsOnAxaSwitchDisclosuresPageAndVerifyTheAddedNoteDisplayedWithoutAnyError() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();

        if (!data.get("hadTreatmentInHospitalOrConsultedSpecialist").isEmpty()){
            journeyAxaSwitchDisclosuresPage.selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadTreatmentInHospitalOrConsultedSpecialist")){
                journeyAxaSwitchDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAxaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAxaSwitchDisclosuresPage.clickExtendNoteResultButton("hadTreatmentInHospitalOrConsultedSpecialist");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getIllnessDisabilityDescriptionNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),note.get("noteIllnessDisability"),
                            "[Axa Switch Disclosures] Nature of illness/disability description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getTreatmentReceivedDescriptionNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),note.get("noteTreatmentReceived"),
                            "[Axa Switch Disclosures] Treatment received of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getIllnessDisabilityAndTreatmentReceivedNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),note.get("noteIllnessTreatmentReceived"),
                            "[Axa Switch Disclosures] Nature of illness/disability and treatment received of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessBeganNoteResult("hadTreatmentInHospitalOrConsultedSpecialist",context.clientJourneyContext.getProduct()),note.get("noteDateOfIllnessBegan"),
                        "[Axa Switch Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    if(!StringArrayUtils.isBlankString(note.get("noteDateOfIllnessEnded"))){
                        context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessEndedNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),note.get("noteDateOfIllnessEnded"),
                                "[Axa Switch Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                    } else {
                        context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessEndedNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),"-",
                                "[Axa Switch Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                    }
                }
                context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getPresentStateOfConditionNoteResult("hadTreatmentInHospitalOrConsultedSpecialist"),note.get("notePresentStateOfHealth"),
                        "[Axa Switch Disclosures] Present state of condition of added note is displayed with ERROR");
            }
        } else {
            journeyAxaSwitchDisclosuresPage.selectOptionOfHadTreatmentInHospitalOrConsultedSpecialistQuestion("No");
        }

        if (!data.get("haveAnyTreatmentConsultationPlanned").isEmpty()){
            journeyAxaSwitchDisclosuresPage.selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion("Yes");
            for (HashMap<String,String> note : data.get("haveAnyTreatmentConsultationPlanned")){
                journeyAxaSwitchDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAxaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("haveAnyTreatmentConsultationPlanned"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("haveAnyTreatmentConsultationPlanned"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getMemberNameOfNoteResult("haveAnyTreatmentConsultationPlanned"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Axa Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAxaSwitchDisclosuresPage.clickExtendNoteResultButton("haveAnyTreatmentConsultationPlanned");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getIllnessDisabilityDescriptionNoteResult("haveAnyTreatmentConsultationPlanned"),note.get("noteIllnessDisability"),
                            "[Axa Switch Disclosures] Nature of illness/disability description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessBeganNoteResult("haveAnyTreatmentConsultationPlanned",context.clientJourneyContext.getProduct()),note.get("noteDateOfIllnessBegan"),
                            "[Axa Switch Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                    if(!StringArrayUtils.isBlankString(note.get("noteDateOfIllnessEnded"))){
                        context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessEndedNoteResult("haveAnyTreatmentConsultationPlanned"),note.get("noteDateOfIllnessEnded"),
                                "[Axa Switch Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                    } else {
                        context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessEndedNoteResult("haveAnyTreatmentConsultationPlanned"),"-",
                                "[Axa Switch Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                    }
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getPlannedOrPendingConsultationsNoteResult("haveAnyTreatmentConsultationPlanned"),note.get("notePlannedConsultations"),
                            "[Axa Switch Disclosures] Details of planned/pending consultations of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getIllnessDisabilityAndTreatmentReceivedNoteResult("haveAnyTreatmentConsultationPlanned"),note.get("noteIllnessTreatmentReceived"),
                            "[Axa Switch Disclosures] Nature of illness/disability and treatment received of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getDateOfIllnessBeganNoteResult("haveAnyTreatmentConsultationPlanned",context.clientJourneyContext.getProduct()),note.get("noteDateOfIllnessBegan"),
                            "[Axa Switch Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaSwitchDisclosuresPage.getPresentStateOfConditionNoteResult("haveAnyTreatmentConsultationPlanned"),note.get("notePresentStateOfHealth"),
                            "[Axa Switch Disclosures] Present state of condition of added note is displayed with ERROR");
            }}
        } else {
            journeyAxaSwitchDisclosuresPage.selectOptionOfHaveAnyTreatmentConsultationInvestigationDiagnosticQuestion("No");
        }
    }
}
