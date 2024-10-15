package core.stepdefinitions.journeystepdefinitions.policy.Axa;

import core.context.TestContext;
import core.pages.Journey.Axa.JourneyAxaFMUDisclosuresPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.HashMap;
import java.util.List;

public class JourneyAxaFMUDisclosuresDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAxaFMUDisclosuresPage journeyAxaFMUDisclosuresPage;

    public JourneyAxaFMUDisclosuresDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAxaFMUDisclosuresPage = new JourneyAxaFMUDisclosuresPage(context.driver);
    }

    @Then("I should see Axa FMU Disclosures page without any error")
    public void iShouldSeeAxaFMUDisclosuresPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAxaFMUDisclosuresPage.isAXAFMUDisclosuresPageDisplayed(),
                "Axa FMU Disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Axa FMU Disclosures] Error message is displayed when navigating to page");
    }

    @And("I click on No button to all questions on Axa FMU Disclosures page")
    public void iClickOnNoButtonToAllQuestionsOnAxaFMUDisclosuresPage() {
        journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion("No");
        journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSeenMedicalPractitionerQuestion("No");
        journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneHadAnyMedicalConditionQuestion("No");
    }

    @And("I answer all questions on Axa FMU Disclosures page")
    public void iAnswerAllQuestionsOnAxaFMUDisclosuresPage() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        if (!data.get("hadConsultedWithSpecialist").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadConsultedWithSpecialist")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion("No");
        }

        if (!data.get("hadSeenMedicalPractitioner").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSeenMedicalPractitionerQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadSeenMedicalPractitioner")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSeenMedicalPractitionerQuestion("No");
        }

        if (!data.get("hadAnyMedicalConditionOrHealthProblem").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneHadAnyMedicalConditionQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadAnyMedicalConditionOrHealthProblem")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneHadAnyMedicalConditionQuestion("No");
        }
    }

    @And("I answer all questions on Axa FMU Disclosures page and verify the added note displayed without any error")
    public void iAnswerAllQuestionsOnAxaFMUDisclosuresPageAndVerifyTheAddedNoteDisplayedWithoutAnyError() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        if (!data.get("hadConsultedWithSpecialist").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadConsultedWithSpecialist")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAxaFMUDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadConsultedWithSpecialist"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadConsultedWithSpecialist"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadConsultedWithSpecialist"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAxaFMUDisclosuresPage.clickExtendNoteResultButton("hadConsultedWithSpecialist");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessDisabilityDescriptionNoteResult("hadConsultedWithSpecialist"),note.get("noteIllnessDisability"),
                            "[Axa FMU Disclosures] Nature of illness/disability description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getTreatmentReceivedDescriptionNoteResult("hadConsultedWithSpecialist"),note.get("noteTreatmentReceived"),
                            "[Axa FMU Disclosures] Treatment received of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessTreatmentReceivedDescriptionNoteResult("hadConsultedWithSpecialist"),note.get("noteIllnessTreatmentReceived"),
                            "[Axa FMU Disclosures] Illness treatment received of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessBeganNoteResult("hadConsultedWithSpecialist"),note.get("noteDateOfIllnessBegan"),
                        "[Axa FMU Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfIllnessEnded"))){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadConsultedWithSpecialist"),note.get("noteDateOfIllnessEnded"),
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadConsultedWithSpecialist"),"-",
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getPresentStateOfConditionNoteResult("hadConsultedWithSpecialist"),note.get("notePresentStateOfHealth"),
                        "[Axa FMU Disclosures] Present state of condition of added note is displayed with ERROR");
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSpecialistAdmissionsIllnessQuestion("No");
        }

        if (!data.get("hadSeenMedicalPractitioner").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSeenMedicalPractitionerQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadSeenMedicalPractitioner")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAxaFMUDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadSeenMedicalPractitioner"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadSeenMedicalPractitioner"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadSeenMedicalPractitioner"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAxaFMUDisclosuresPage.clickExtendNoteResultButton("hadSeenMedicalPractitioner");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessDisabilityDescriptionNoteResult("hadSeenMedicalPractitioner"),note.get("noteIllnessDisability"),
                            "[Axa FMU Disclosures] Nature of illness/disability description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getTreatmentReceivedDescriptionNoteResult("hadSeenMedicalPractitioner"),note.get("noteTreatmentReceived"),
                            "[Axa FMU Disclosures] Treatment received of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessTreatmentReceivedDescriptionNoteResult("hadSeenMedicalPractitioner"),note.get("noteIllnessTreatmentReceived"),
                            "[Axa FMU Disclosures] Illness treatment received of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessBeganNoteResult("hadSeenMedicalPractitioner"),note.get("noteDateOfIllnessBegan"),
                        "[Axa FMU Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfIllnessEnded"))){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadSeenMedicalPractitioner"),note.get("noteDateOfIllnessEnded"),
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadSeenMedicalPractitioner"),"-",
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getPresentStateOfConditionNoteResult("hadSeenMedicalPractitioner"),note.get("notePresentStateOfHealth"),
                        "[Axa FMU Disclosures] Present state of condition of added note is displayed with ERROR");
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneSeenMedicalPractitionerQuestion("No");
        }

        if (!data.get("hadAnyMedicalConditionOrHealthProblem").isEmpty()){
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneHadAnyMedicalConditionQuestion("Yes");
            for (HashMap<String,String> note : data.get("hadAnyMedicalConditionOrHealthProblem")){
                journeyAxaFMUDisclosuresPage.addDisclosureNote(context, note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAxaFMUDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadAnyMedicalConditionOrHealthProblem"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadAnyMedicalConditionOrHealthProblem"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getMemberNameOfNoteResult("hadAnyMedicalConditionOrHealthProblem"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Axa FMU Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAxaFMUDisclosuresPage.clickExtendNoteResultButton("hadAnyMedicalConditionOrHealthProblem");
                if (context.clientJourneyContext.getProduct().equalsIgnoreCase("health-on-line - Health for You")){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessDisabilityDescriptionNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("noteIllnessDisability"),
                            "[Axa FMU Disclosures] Nature of illness/disability description of added note is displayed with ERROR");
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getTreatmentReceivedDescriptionNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("noteTreatmentReceived"),
                            "[Axa FMU Disclosures] Treatment received of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getIllnessTreatmentReceivedDescriptionNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("noteIllnessTreatmentReceived"),
                            "[Axa FMU Disclosures] Illness treatment received of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessBeganNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("noteDateOfIllnessBegan"),
                        "[Axa FMU Disclosures] Date of illness/disability began of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfIllnessEnded"))){
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("noteDateOfIllnessEnded"),
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getDateOfIllnessEndedNoteResult("hadAnyMedicalConditionOrHealthProblem"),"-",
                            "[Axa FMU Disclosures] Date of illness/disability ended of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAxaFMUDisclosuresPage.getPresentStateOfConditionNoteResult("hadAnyMedicalConditionOrHealthProblem"),note.get("notePresentStateOfHealth"),
                        "[Axa FMU Disclosures] Present state of condition of added note is displayed with ERROR");
            }
        } else {
            journeyAxaFMUDisclosuresPage.selectOptionOfAnyoneHadAnyMedicalConditionQuestion("No");
        }
    }
}
