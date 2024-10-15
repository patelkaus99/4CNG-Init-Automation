package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.api.AgencyCode.AgencyCodeApi;
import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyMedicalHistoryPage;
import core.pages.generic.FlashMessage;
import core.pages.generic.HelperTextPopup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.List;

public class JourneyMedicalHistoryDefinitions {
    private final TestContext context;
    private final AgencyCodeApi agencyCodeApi;
    private final FlashMessage flashMessage;
    private final JourneyMedicalHistoryPage journeyMedicalHistoryPage;
    private final HelperTextPopup helperTextPopup;
    private List<String> listProductHasActiveAgencyCodeAssigned;

    public JourneyMedicalHistoryDefinitions(TestContext context){
        this.context = context;
        agencyCodeApi = new AgencyCodeApi(context);
        flashMessage = new FlashMessage(context.driver);
        journeyMedicalHistoryPage = new JourneyMedicalHistoryPage(context.driver);
        helperTextPopup = new HelperTextPopup(context.driver);
    }

    @Then("I should see Medical History page without any error")
    public void iShouldSeeMedicalHistoryPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyMedicalHistoryPage.isMedicalHistoryPageDisplayed(),
                "Medical History page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Medical History] Error message is displayed when navigating to page");
        listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("AXA Health"))){
            //context.softAssertion.assertTrue(journeyMedicalHistoryPage.areAXAQuestionsDisplayed(), "[Medical History] AXA Questions are displayed with ERROR");
        }
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("VitalityHealth"))){
            context.softAssertion.assertTrue(journeyMedicalHistoryPage.isVitalityQuestionsDisplayed(), "[Medical History] Vitality Question are displayed with ERROR");
        }
    }

    @Then("I should see Medical History page and all elements displayed without any error")
    public void iShouldSeeMedicalHistoryPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyMedicalHistoryPage.isMedicalHistoryPageDisplayed(),
                "Medical History page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Medical History] Error message is displayed when navigating to page");
        //Verify Introduced text:
        context.softAssertion.assertEquals(journeyMedicalHistoryPage.getIntroducedText(), "An opportunity to discuss and make notes on the client's previous medical history",
                "[Medical History] Introduced text is displayed with ERROR");

        listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("AXA Health"))){
            //context.softAssertion.assertTrue(journeyMedicalHistoryPage.areAXAQuestionsDisplayed(), "[Medical History] AXA Questions are displayed with ERROR");
            //Verify AXA question helper text:
            journeyMedicalHistoryPage.clickAXAQuestionHelperTextIcon();
            context.softAssertion.assertEquals(journeyMedicalHistoryPage.getHelperTextHeader(),"AXA Coverage Details");
            context.softAssertion.assertEquals(journeyMedicalHistoryPage.getHelperTextBody(),
                    "If you choose the moratorium option, there are some other specified conditions that we will not cover (as listed below).\n" +
                            "If you have diabetes, treatment of the specified conditions below are also not covered:\n" +
                            "Diabetes\n" +
                            "Coronary heart disease (ischaemic heart disease)\n" +
                            "Cataracts\n" +
                            "Disease to the retina in the eye caused by diabetes (diabetic retinopathy)\n" +
                            "Disease in the kidneys caused by diabetes (diabetic renal disease)\n" +
                            "Arterial disease\n" +
                            "Stroke\n" +
                            "If you are having treatment for high blood pressure, treatment of the specified conditions below are also not covered:\n" +
                            "Raised blood pressure (hypertension)\n" +
                            "Coronary heart disease (ischaemic heart disease)\n" +
                            "Stroke\n" +
                            "Kidney failure caused by high blood pressure (hypertensive renal failure)\n" +
                            "If you are under investigation, having treatment or are undergoing monitoring as a result of a Prostate Specific Antigen (PSA) test, we will not cover treatment of:\n" +
                            "Any prostate conditions",
                    "[Medical History] AXA question helper text is displayed with ERROR");
            journeyMedicalHistoryPage.clickCloseHelperTextPopup();
        }
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("VitalityHealth"))){
            context.softAssertion.assertTrue(journeyMedicalHistoryPage.isVitalityQuestionsDisplayed(), "[Client Details] Vitality Question are displayed with ERROR");
            //Verify Vitality question helper text:
            journeyMedicalHistoryPage.clickVitalityQuestionHelperTextIcon();
            context.softAssertion.assertEquals(journeyMedicalHistoryPage.getHelperTextHeader(),"Vitality Question");
            context.softAssertion.assertEquals(journeyMedicalHistoryPage.getHelperTextBody(),
                    "Answering ‘No’ to this declaration means that our Moratorium+ discount will be applied to the plan.\n" +
                            "If we learn that any person insured has falsely answered ‘No’ to this declaration, we will treat this as a medical non-disclosure. In this instance, we reserve the " +
                            "right to remove the Moratorium+ discount. We will then apply our standard Moratorium terms to the plan. The Moratorium+ discount will be removed from the plan start " +
                            "date. Eligible claims may be paused until any additional premiums are paid because of the non-disclosure.\n" +
                            "You do not need to tell us about the following:\n" +
                            "Acid Reflux managed at primary care level\n" +
                            "Acne\n" +
                            "All Allergies - unless still being investigated/undergoing tests or under the care of a specialist/consultant\n" +
                            "Anaemia – B12/Pernicious\n" +
                            "Asthma managed at primary care level only with no hospitalisation in the last 5 years\n" +
                            "BPH (benign prostatic hypertrophy) or other post-treatment benign prostate disease which has been stable for at least 18 months\n" +
                            "Conjunctivitis\n" +
                            "Dermatitis\n" +
                            "Ear Infections\n" +
                            "Eczema\n" +
                            "Gout\n" +
                            "Grommets\n" +
                            "Haemorrhoids/Piles managed at primary care level with medication only\n" +
                            "Hayfever\n" +
                            "Hiatus Hernia managed at primary care level with medication only\n" +
                            "High blood pressure and/or high cholesterol that has never required you to see anyone other than your GP\n" +
                            "Indigestion managed at primary care level and not under investigation\n" +
                            "Minor illnesses such as colds and flu which fully resolve within three weeks or less from their beginning\n" +
                            "Oral contraception and HRT\n" +
                            "Physiotherapy more than 6 months ago, where the condition you required physiotherapy for has fully resolved\n" +
                            "Prescribed or over the counter medication where you took it for less than three weeks and the condition is fully resolved\n" +
                            "Sinusitis\n" +
                            "Stable Type II diabetes without complications which has been managed exclusively through routine check-ups with a nurse at your GP practice with either diet or no " +
                            "more than one tablet and has not required inpatient or outpatient care\n" +
                            "Underactive thyroid\n" +
                            "Urinary tract infections or cystitis which has been managed at primary care level only and is not under investigation\n" +
                            "Advice relating to routine dental or optical maintenance\n" +
                            "Treatment that has already taken place relating to the following:\n" +
                            "gall bladder removal (if due to gallstones)\n" +
                            "hysterectomy (provided not related to any cancer)\n" +
                            "Tonsillectomy or adenoidectomy\n" +
                            "appendectomy\n" +
                            "wisdom teeth removal\n" +
                            "fractures (provided no pins or plates are in place) where you are experiencing no symptoms and have been discharged from follow-up six months ago or greater\n" +
                            "normal and/or natural childbirth where the stay is no longer than 5 days\n" +
                            "For back/spinal conditions, including back pain, and symptoms of sciatica such as leg/buttock pain and Arthritis, joint pain or injury, where there has been symptoms " +
                            "which have lasted for less than one week and do not result in any limitation of activity\n" +
                            "A positive Covid-19 test providing no symptoms were experienced OR symptoms were experienced for less than 12 continuous weeks and are now fully resolved",
                    "[Medical History] Vitality question helper text is displayed with ERROR");
            journeyMedicalHistoryPage.clickCloseHelperTextPopup();
        }
        //Verify helper text of Medical notes:
        journeyMedicalHistoryPage.clickAddMedicalHelperTextIcon();
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextHeader(),"Note");
        context.softAssertion.assertEquals(helperTextPopup.getHelperTextBody(),
                        "Where possible, please obtain the following information from the client in relation to the condition disclosed:\n" +
                        "Diagnosis.\n" +
                        "Nature of symptoms (if no diagnosis made).\n" +
                        "Date of first symptoms and when saw GP/Specialist.\n" +
                        "Nature of treatment received.\n" +
                        "Date of last symptoms/treatment.\n" +
                        "Any known underlying cause.\n" +
                        "Specific location suffered on the body (including the left or right side).\n" +
                        "Any prognosis.",
                "[Medical History] Medical notes helper text is displayed with ERROR");
        helperTextPopup.clickCloseHelperTextPopup();
    }

    @And("I answer all questions on Medical History page")
    public void iAnswerAllQuestionsOnMedicalHistoryPage() {
        //List<String> listProductHasActiveAgencyCodeAssigned = new ArrayList<>(agencyCodeApi.getProductNameWithActiveAgencyCode().keySet());
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("AXA Health"))){
            journeyMedicalHistoryPage.selectAnswerOfAXAQuestionOfPrimary(context);
            if (!context.getClientJourney().getPartner().isEmpty()){
                journeyMedicalHistoryPage.selectAnswerOfAXAQuestionOfPartner(context);
            }
            if (!context.getClientJourney().getDependant().isEmpty()){
                for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                    journeyMedicalHistoryPage.selectAnswerOfAXAQuestionOfDependant(context, i);
                }
            }
        }
        if (listProductHasActiveAgencyCodeAssigned.stream().anyMatch(product -> product.contains("VitalityHealth"))){
            journeyMedicalHistoryPage.selectAnswerOfVitalityQuestion(context);
        }
    }

    @And("I add Medical notes in case any applicants have medical history")
    public void iAddMedicalNotesInCaseAnyApplicantsHaveMedicalHistory() {
        if(!context.getClientJourney().getPrimaryMedicalNote().get("medicalCondition").isEmpty()){
            journeyMedicalHistoryPage.clickOnAddMedicalNoteButton();
            journeyMedicalHistoryPage.enterAllRequiredDataForMedicalNoteOfPrimary(context);
            journeyMedicalHistoryPage.clickAddNoteButton();
            //Verify add medical note successfully:
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Medical note has been successfully created",
                    "[Medical History] Create medical note successfully message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
        }
        if (!context.getClientJourney().getPartner().isEmpty()){
            if(!context.getClientJourney().getPartnerMedicalNote().get("medicalCondition").isEmpty()){
                journeyMedicalHistoryPage.clickOnAddMedicalNoteButton();
                journeyMedicalHistoryPage.enterAllRequiredDataForMedicalNoteOfPartner(context);
                journeyMedicalHistoryPage.clickAddNoteButton();
                //Verify add medical note successfully:
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Medical note has been successfully created",
                        "[Medical History] Create medical note successfully message is displayed with ERROR");
                flashMessage.clickCloseSuccessMsgButton();
            }
        }
        if (!context.getClientJourney().getDependant().isEmpty()){
            for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                if(!context.getClientJourney().getDependantMedicalNote(i).get("medicalCondition").isEmpty()){
                    journeyMedicalHistoryPage.clickOnAddMedicalNoteButton();
                    journeyMedicalHistoryPage.enterAllRequiredDataForMedicalNoteOfDependant(context,i);
                    journeyMedicalHistoryPage.clickAddNoteButton();
                    //Verify add medical note successfully:
                    context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Medical note has been successfully created",
                            "[Medical History] Create medical note successfully message is displayed with ERROR");
                    flashMessage.clickCloseSuccessMsgButton();
                }
            }
        }

    }
}
