package core.stepdefinitions.journeystepdefinitions.clientdata;

import core.context.TestContext;
import core.pages.Journey.clientdata.JourneyApplicantsPage;
import core.pages.generic.FlashMessage;
import core.utils.RandomUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import java.util.ArrayList;
import java.util.List;

public class JourneyApplicantsDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyApplicantsPage journeyApplicantsPage;

    public JourneyApplicantsDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyApplicantsPage = new JourneyApplicantsPage(context.driver);
    }

    @Then("I should see Applicants page without any error")
    public void iShouldSeeApplicantsPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyApplicantsPage.isApplicantsPageDisplayed(),
                "Applicants page is displayed with ERROR");
    }

    @Then("I should see Applicants page and all elements displayed without any error")
    public void iShouldSeeApplicantsPageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyApplicantsPage.isApplicantsPageDisplayed(),
                "Applicants page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Applicants] Error message is displayed when navigating to page");
        //Verify Complance note:
        context.softAssertion.assertEquals(journeyApplicantsPage.getComplianceNoteText(), "Compliance note\n" +
                "You need to confirm with the client that you have permission to add the additional member(s) and they also have permission to discuss the quote on their behalf.",
                "[Applicants] Compliance note is displayed with ERROR: ");
        //Verify Primary name in table:
        if(context.getClientJourney().getPrimaryTitle().equals("Other")){
            context.softAssertion.assertEquals(journeyApplicantsPage.getApplicantNameInDetailsOfAllPersonsBeQuotedTable(1), context.clientJourneyContext.getPrimaryApplicantName(),
                    "[Applicants] Primary name in Collect details of all persons to be quoted table is displayed with ERROR");
        } else {
            context.softAssertion.assertEquals(journeyApplicantsPage.getApplicantNameInDetailsOfAllPersonsBeQuotedTable(1), context.getClientJourney().getPrimaryTitle()+" "+context.clientJourneyContext.getPrimaryApplicantName(),
                    "[Applicants] Primary name in Collect details of all persons to be quoted table is displayed with ERROR");
        }
    }

    @And("I click on Add partner button and create new partner")
    public void iClickOnAddPartnerButtonAndCreateNewPartner() throws Exception{
        if(!context.getClientJourney().getPartner().isEmpty()){
            String partnerFirstName = RandomUtils.getRandomFirstName(context.getClientJourney().getPartnerGenderAtBirth());
            String partnerLastName = RandomUtils.getRandomLastName();
            String partnerMiddleName = RandomUtils.getRandomMiddleName();
            String partnerEmailAddress = partnerFirstName.toLowerCase().replace("'","")+partnerLastName.toLowerCase().replace("'","")+"@test.com";
            System.out.println("partner name: "+partnerFirstName+" "+partnerLastName);
            journeyApplicantsPage.clickOnAddPartnerButton();
            journeyApplicantsPage.enterAllRequiredDataForPartner(context,partnerFirstName,partnerMiddleName,partnerLastName,partnerEmailAddress);
            //Verify:
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Applicant has been successfully created",
                    "[Applicants] Created applicant successfully message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertEquals(journeyApplicantsPage.getRecentlyAddedApplicantName(), context.getClientJourney().getPartnerTitle()+" "+partnerFirstName+" "+partnerLastName,
                    "[Applicants] Recently added partner name is displayed with ERROR");
        } else {
            throw new Exception("Cannot Add Partner because of missing Partner data in data file.");
        }
    }

    @And("I click on Add dependant button and create new dependant")
    public void iClickOnAddDependantButtonAndCreateNewDependant() throws Exception{
        if(!context.getClientJourney().getDependant().isEmpty()){
            for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                String dependantFirstName = RandomUtils.getRandomFirstName(context.getClientJourney().getDependantGenderAtBirth(i));
                String dependantLastName = RandomUtils.getRandomLastName();
                String dependantMiddleName = RandomUtils.getRandomMiddleName();
                String dependantEmailAddress = dependantFirstName.toLowerCase().replace("'","")+dependantLastName.toLowerCase().replace("'","")+"@test.com";
                System.out.println("dependant "+(i+1)+" name: "+dependantFirstName+" "+dependantLastName);
                journeyApplicantsPage.clickOnAddDependantButton();
                journeyApplicantsPage.enterAllRequiredDataForDependant(context, i,dependantFirstName,dependantMiddleName,dependantLastName,dependantEmailAddress);
                //Verify:
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Applicant has been successfully created",
                        "[Applicants] Created applicant successfully message is displayed with ERROR");
                flashMessage.clickCloseSuccessMsgButton();
                context.softAssertion.assertEquals(journeyApplicantsPage.getRecentlyAddedApplicantName(), context.getClientJourney().getDependantTitle(i)+" "+dependantFirstName+" "+dependantLastName,
                        "[Applicants] Recently added dependant name is displayed with ERROR");
            }
        } else {
            throw new Exception("Cannot Add Dependant because of missing Dependant data in data file.");
        }
    }

    @And("I add partner and dependant in case client has a partner or dependant")
    public void iAddPartnerAndDependantInCaseClientHasAPartnerOrDependant() throws Exception{
        List<String> applicants = context.clientJourneyContext.getAllApplicantsName();
        //Add partner if client has partner:
        if(!context.getClientJourney().getPartner().isEmpty()){
            String partnerFirstName = RandomUtils.getRandomFirstName(context.getClientJourney().getPartnerGenderAtBirth());
            String partnerLastName = RandomUtils.getRandomLastName();
            String partnerMiddleName = RandomUtils.getRandomMiddleName();
            String partnerEmailAddress = partnerFirstName.toLowerCase().replace("'","")+partnerLastName.toLowerCase().replace("'","")+"@test.com";
            applicants.add(partnerFirstName+" "+partnerLastName);
            System.out.println("partner name: "+partnerFirstName+" "+partnerLastName);
            context.clientJourneyContext.setPartnerApplicantName(partnerFirstName+" "+partnerLastName);
            journeyApplicantsPage.clickOnAddPartnerButton();
            journeyApplicantsPage.enterAllRequiredDataForPartner(context,partnerFirstName,partnerMiddleName,partnerLastName,partnerEmailAddress);
            //Verify:
            context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Applicant has been successfully created",
                    "[Applicants] Created applicant successfully message is displayed with ERROR");
            flashMessage.clickCloseSuccessMsgButton();
            context.softAssertion.assertEquals(journeyApplicantsPage.getRecentlyAddedApplicantName(), context.getClientJourney().getPartnerTitle()+" "+partnerFirstName+" "+partnerLastName,
                    "[Applicants] Recently added partner name is displayed with ERROR");
        }
        //Add dependant if client has dependant:
        if(!context.getClientJourney().getDependant().isEmpty()){
            List<String> dependantList = new ArrayList<>();
            for(int i=0; i < context.getClientJourney().getDependant().size(); i++){
                String dependantFirstName = RandomUtils.getRandomFirstName(context.getClientJourney().getDependantGenderAtBirth(i));
                String dependantLastName = context.clientJourneyContext.getPrimaryLastName();       //Lastname of dependant is the same with Primary's lastname
                String dependantMiddleName = RandomUtils.getRandomMiddleName();
                String dependantEmailAddress = dependantFirstName.toLowerCase().replace("'","")+dependantLastName.toLowerCase().replace("'","")+"@test.com";
                applicants.add(dependantFirstName+" "+dependantLastName);
                dependantList.add(dependantFirstName+" "+dependantLastName);
                System.out.println("dependant "+(i+1)+" name: "+dependantFirstName+" "+dependantLastName);
                journeyApplicantsPage.clickOnAddDependantButton();
                journeyApplicantsPage.enterAllRequiredDataForDependant(context, i,dependantFirstName,dependantMiddleName,dependantLastName,dependantEmailAddress);
                //Verify:
                context.softAssertion.assertEquals(flashMessage.getSuccessTextMessage(), "Applicant has been successfully created",
                        "[Applicants] Created applicant successfully message is displayed with ERROR");
                flashMessage.clickCloseSuccessMsgButton();
                context.softAssertion.assertEquals(journeyApplicantsPage.getRecentlyAddedApplicantName(), context.getClientJourney().getDependantTitle(i)+" "+dependantFirstName+" "+dependantLastName,
                        "[Applicants] Recently added dependant name is displayed with ERROR");
            }
            context.clientJourneyContext.setDependantApplicantName(dependantList);
        }
        context.clientJourneyContext.setAllApplicantsName(applicants);
    }
}