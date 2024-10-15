package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaSwitchDisclosuresPage;
import core.pages.generic.FlashMessage;
import core.utils.StringArrayUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.HashMap;
import java.util.List;

public class JourneyAvivaSwitchDisclosuresDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAvivaSwitchDisclosuresPage journeyAvivaSwitchDisclosuresPage;

    public JourneyAvivaSwitchDisclosuresDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAvivaSwitchDisclosuresPage = new JourneyAvivaSwitchDisclosuresPage(context.driver);
    }

    @Then("I should see Aviva Switch disclosures page without any error")
    public void iShouldSeeAvivaSwitchDisclosuresPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaSwitchDisclosuresPage.isSwitchDisclosuresPageDisplayed(),
                "Switch disclosures page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Switch disclosures] Error message is displayed when navigating to page");
    }

    @And("I click on No button to all questions on Aviva Switch disclosures page")
    public void iClickOnNoButtonToAllQuestionsOnAvivaSwitchDisclosuresPage() {
        journeyAvivaSwitchDisclosuresPage.selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion("No");
        journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToCancerQuestion("No");
        journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToHeartConditionsQuestion("No");
        journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToMentalIllnessQuestion("No");
    }

    @And("I answer all questions on Aviva Switch disclosures page")
    public void iAnswerAllQuestionsOnAvivaSwitchDisclosuresPage() throws Exception {
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        if (!data.get("symptomsConsultationsTestsTreatments").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion("Yes");
            for (HashMap<String,String> note : data.get("symptomsConsultationsTestsTreatments")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion("No");
        }

        if (!data.get("treatmentsRelateToCancer").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToCancerQuestion("Yes");
            for (HashMap<String,String> note : data.get("treatmentsRelateToCancer")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToCancerQuestion("No");
        }

        if (!data.get("treatmentsRelateToHeartConditions").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToHeartConditionsQuestion("Yes");
            for (HashMap<String, String> note : data.get("treatmentsRelateToHeartConditions")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToHeartConditionsQuestion("No");
        }

        if (!data.get("treatmentsRelateToMentalIllness").isEmpty()) {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToMentalIllnessQuestion("Yes");
            for (HashMap<String, String> note : data.get("treatmentsRelateToMentalIllness")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToMentalIllnessQuestion("No");
        }
    }

    @And("I answer all questions on Aviva Switch disclosures page and verify the answer displayed without any error")
    public void iAnswerAllQuestionsOnAvivaSwitchDisclosuresPageAndVerifyAnswerDisplayedWithoutAnyError() throws Exception{
        HashMap<String, List<HashMap<String, String>>> data = context.getClientJourney().getDisclosureNote();
        if (!data.get("symptomsConsultationsTestsTreatments").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion("Yes");
            for (HashMap<String,String> note : data.get("symptomsConsultationsTestsTreatments")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAvivaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("symptomsConsultationsTestsTreatments"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("symptomsConsultationsTestsTreatments"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("symptomsConsultationsTestsTreatments"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAvivaSwitchDisclosuresPage.clickExtendNoteResultButton("symptomsConsultationsTestsTreatments");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getConditionsOrSymptomsNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteCondition"),
                        "[Aviva Switch Disclosures] Condition/symptoms description of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfConsultationNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteDateOfConsultation"),
                        "[Aviva Switch Disclosures] Start date of consultation of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfLastSymptom"))){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteDateOfLastSymptom"),
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("symptomsConsultationsTestsTreatments"),"-",
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getTreatmentReceivedNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteTreatmentReceived"),
                        "[Aviva Switch Disclosures] Treatment received of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getPresentStateOfHealthNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteCurrentStateOfHealth"),
                        "[Aviva Switch Disclosures] Present state of health of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getFurtherConsultationNeededNoteResult("symptomsConsultationsTestsTreatments"),note.get("noteForeseeableTreatment"),
                        "[Aviva Switch Disclosures] Further consultation needed? of added note is displayed with ERROR");
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfSymptomsConsultationsTestsTreatmentsQuestion("No");
        }

        if (!data.get("treatmentsRelateToCancer").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToCancerQuestion("Yes");
            for (HashMap<String,String> note : data.get("treatmentsRelateToCancer")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAvivaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToCancer"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToCancer"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToCancer"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAvivaSwitchDisclosuresPage.clickExtendNoteResultButton("treatmentsRelateToCancer");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getConditionsOrSymptomsNoteResult("treatmentsRelateToCancer"),note.get("noteCondition"),
                        "[Aviva Switch Disclosures] Condition/symptoms description of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfConsultationNoteResult("treatmentsRelateToCancer"),note.get("noteDateOfConsultation"),
                        "[Aviva Switch Disclosures] Start date of consultation of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfLastSymptom"))){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToCancer"),note.get("noteDateOfLastSymptom"),
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToCancer"),"-",
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getTreatmentReceivedNoteResult("treatmentsRelateToCancer"),note.get("noteTreatmentReceived"),
                        "[Aviva Switch Disclosures] Treatment received of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getPresentStateOfHealthNoteResult("treatmentsRelateToCancer"),note.get("noteCurrentStateOfHealth"),
                        "[Aviva Switch Disclosures] Present state of health of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getFurtherConsultationNeededNoteResult("treatmentsRelateToCancer"),note.get("noteForeseeableTreatment"),
                        "[Aviva Switch Disclosures] Further consultation needed? of added note is displayed with ERROR");
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToCancerQuestion("No");
        }

        if (!data.get("treatmentsRelateToHeartConditions").isEmpty()){
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToHeartConditionsQuestion("Yes");
            for (HashMap<String, String> note : data.get("treatmentsRelateToHeartConditions")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAvivaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToHeartConditions"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToHeartConditions"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToHeartConditions"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAvivaSwitchDisclosuresPage.clickExtendNoteResultButton("treatmentsRelateToHeartConditions");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getConditionsOrSymptomsNoteResult("treatmentsRelateToHeartConditions"),note.get("noteCondition"),
                        "[Aviva Switch Disclosures] Condition/symptoms description of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfConsultationNoteResult("treatmentsRelateToHeartConditions"),note.get("noteDateOfConsultation"),
                        "[Aviva Switch Disclosures] Start date of consultation of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfLastSymptom"))){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToHeartConditions"),note.get("noteDateOfLastSymptom"),
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToHeartConditions"),"-",
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getTreatmentReceivedNoteResult("treatmentsRelateToHeartConditions"),note.get("noteTreatmentReceived"),
                        "[Aviva Switch Disclosures] Treatment received of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getPresentStateOfHealthNoteResult("treatmentsRelateToHeartConditions"),note.get("noteCurrentStateOfHealth"),
                        "[Aviva Switch Disclosures] Present state of health of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getFurtherConsultationNeededNoteResult("treatmentsRelateToHeartConditions"),note.get("noteForeseeableTreatment"),
                        "[Aviva Switch Disclosures] Further consultation needed? of added note is displayed with ERROR");
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToHeartConditionsQuestion("No");
        }

        if (!data.get("treatmentsRelateToMentalIllness").isEmpty()) {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToMentalIllnessQuestion("Yes");
            for (HashMap<String, String> note : data.get("treatmentsRelateToMentalIllness")){
                journeyAvivaSwitchDisclosuresPage.addDisclosureNote(context,note);
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Disclosure note has been successfully created");
                flashMessage.clickCloseSuccessMsgButton();

                //Verify note result:
                journeyAvivaSwitchDisclosuresPage.sleep(1000);
                if(note.get("noteMember").equalsIgnoreCase("primary")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToMentalIllness"),context.clientJourneyContext.getPrimaryApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").equalsIgnoreCase("partner")){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToMentalIllness"),context.clientJourneyContext.getPartnerApplicantName(),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                } else if(note.get("noteMember").toLowerCase().contains("dependant")){
                    int i = Integer.parseInt(StringArrayUtils.convertStringToArrayList(note.get("noteMember")," ").get(1));
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getMemberNameOfNoteResult("treatmentsRelateToMentalIllness"),context.clientJourneyContext.getDependantApplicantName(i-1),
                            "[Aviva Switch Disclosures] Member name of added note is displayed with ERROR");
                }
                journeyAvivaSwitchDisclosuresPage.clickExtendNoteResultButton("treatmentsRelateToMentalIllness");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getConditionsOrSymptomsNoteResult("treatmentsRelateToMentalIllness"),note.get("noteCondition"),
                        "[Aviva Switch Disclosures] Condition/symptoms description of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfConsultationNoteResult("treatmentsRelateToMentalIllness"),note.get("noteDateOfConsultation"),
                        "[Aviva Switch Disclosures] Start date of consultation of added note is displayed with ERROR");
                if(!StringArrayUtils.isBlankString(note.get("noteDateOfLastSymptom"))){
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToMentalIllness"),note.get("noteDateOfLastSymptom"),
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                } else {
                    context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getDateOfLastSymptomOrTreatmentNoteResult("treatmentsRelateToMentalIllness"),"-",
                            "[Aviva Switch Disclosures] Date of last symptoms / treatment of added note is displayed with ERROR");
                }
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getTreatmentReceivedNoteResult("treatmentsRelateToMentalIllness"),note.get("noteTreatmentReceived"),
                        "[Aviva Switch Disclosures] Treatment received of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getPresentStateOfHealthNoteResult("treatmentsRelateToMentalIllness"),note.get("noteCurrentStateOfHealth"),
                        "[Aviva Switch Disclosures] Present state of health of added note is displayed with ERROR");
                context.softAssertion.assertEquals(journeyAvivaSwitchDisclosuresPage.getFurtherConsultationNeededNoteResult("treatmentsRelateToMentalIllness"),note.get("noteForeseeableTreatment"),
                        "[Aviva Switch Disclosures] Further consultation needed? of added note is displayed with ERROR");
            }
        } else {
            journeyAvivaSwitchDisclosuresPage.selectOptionOfTreatmentsRelateToMentalIllnessQuestion("No");
        }
    }
}
