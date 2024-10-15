package core.stepdefinitions.journeystepdefinitions.policy.Bupa;

import core.context.TestContext;
import core.pages.Journey.Bupa.JourneyBupaGMCDMCNumberPage;
import core.pages.Journey.JourneyBasePage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;

import java.util.Arrays;
import java.util.List;

public class JourneyBupaGMCDMCNumberDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyBasePage journeyBasePage;
    private final JourneyBupaGMCDMCNumberPage journeyBupaGMCDMCNumberPage;

    public JourneyBupaGMCDMCNumberDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyBasePage = new JourneyBasePage(context.driver);
        journeyBupaGMCDMCNumberPage = new JourneyBupaGMCDMCNumberPage(context.driver);
    }

    @And("I check if client occupation is medical to provide GMC-DMC number")
    public void iCheckIfClientOccupationIsMedicalToProvideGMCDMCNumber(){
        List<String> medicalOccupation = Arrays.asList("Doctor","Doctor - Retired","Medical Practitioner - GP","Medical Practitioner - surgeon","Dentist","Dentist - Retired","Dental Assistant","Dental Hygienist");
        if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") && medicalOccupation.contains(context.getClientJourney().getPrimaryOccupation())){
            context.softAssertion.assertTrue(journeyBupaGMCDMCNumberPage.isBupaGMCDMCNumberPageDisplayed(),
                    "Bupa GMC/DMC number page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[GMC/DMC Number] Error message is displayed when navigating to page");
            journeyBupaGMCDMCNumberPage.enterGMCDMCNumber("1234567");
            journeyBasePage.clickSaveAndContinueButton();
        }

    }

    @And("I check if client occupation is medical to provide GMC-DMC number and verify GMC-DMC number page")
    public void iCheckIfClientOccupationIsMedicalToProvideGMCDMCNumberAndVerifyGMCDMCNumberPage(){
        List<String> medicalOccupation = Arrays.asList("Doctor","Doctor - Retired","Medical Practitioner - GP","Medical Practitioner - surgeon","Dentist","Dentist - Retired","Dental Assistant","Dental Hygienist");
        if (context.clientJourneyContext.getUnderwritingStyle().equalsIgnoreCase("new") && medicalOccupation.contains(context.getClientJourney().getPrimaryOccupation())){
            context.softAssertion.assertTrue(journeyBupaGMCDMCNumberPage.isBupaGMCDMCNumberPageDisplayed(),
                    "Bupa GMC/DMC number page is displayed with ERROR");
            context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[GMC/DMC Number] Error message is displayed when navigating to page");
            //Verify helper text:
            context.softAssertion.assertEquals(journeyBupaGMCDMCNumberPage.getGMCDMCNumberHelperText(), "Discount applied\n" +
                    "As the client has disclosed that they are a member of the General Medical Council or Dental Medical Council a discount has been applied to the policy. " +
                    "In order for your client to be eligible for the discount applied you will need to obtain the clients GMC or DMC number.",
                    "[GMC/DMC Number] GMC/DMC Number helper text is displayed with ERROR");
            journeyBupaGMCDMCNumberPage.enterGMCDMCNumber("1234567");
            journeyBasePage.clickSaveAndContinueButton();
        }

    }
}
