package core.stepdefinitions.journeystepdefinitions.policy.Aviva;

import core.context.TestContext;
import core.pages.Journey.Aviva.JourneyAvivaHealthDeclarationPage;
import core.pages.generic.FlashMessage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class JourneyAvivaHealthDeclarationDefinitions {
    private final TestContext context;
    private final FlashMessage flashMessage;
    private final JourneyAvivaHealthDeclarationPage journeyAvivaHealthDeclarationPage;

    public JourneyAvivaHealthDeclarationDefinitions(TestContext context){
        this.context = context;
        flashMessage = new FlashMessage(context.driver);
        journeyAvivaHealthDeclarationPage = new JourneyAvivaHealthDeclarationPage(context.driver);
    }

    @Then("I should see Aviva Health Declaration page without any error")
    public void iShouldSeeAvivaHealthDeclarationPageWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaHealthDeclarationPage.isAvivaHealthDeclarationPageDisplayed(),
                "Aviva Health Declaration page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva Health Declaration] Error message is displayed when navigating to page");
    }

    @Then("I should see Aviva Health Declaration page and all elements displayed without any error")
    public void iShouldSeeAvivaHealthDeclarationPagePageAndAllElementsDisplayedWithoutAnyError() {
        context.softAssertion.assertTrue(journeyAvivaHealthDeclarationPage.isAvivaHealthDeclarationPageDisplayed(),
                "Aviva Health Declaration page is displayed with ERROR");
        context.softAssertion.assertFalse(flashMessage.isErrorFlashMessageDisplayed(), "[Aviva Health Declaration] Error message is displayed when navigating to page");
        //Verify introduced text:
        context.softAssertion.assertEquals(journeyAvivaHealthDeclarationPage.getAvivaHealthDeclarationIntroducedText(),
                "Health Declaration\n" +
                        "Your application will now be electronically submitted to Aviva. Your policy will be enrolled and commence from the start date you have chosen. A policy number will " +
                        "be generated, and you will receive your documentation in the post. Within the documentation will be the medical questionnaire I referenced earlier in the call. " +
                        "Please complete the medical questionnaire and return this to Aviva. They will then determine based on your disclosures if any medical conditions will be excluded " +
                        "from cover. Aviva will then issue documents to you confirming if any exclusions have been applied. If any new conditions or symptoms arise in the meantime, providing " +
                        "it is after the start date you have chosen then a claim can be made and will be assessed subject to the benefit options selected and the general Terms & Conditions.\n" +
                        "\n"+
                        "If the client would like an indication of terms prior to onboarding, please contact Aviva's underwriting team prior to progressing to the next stage.",
                "[Aviva Health Declaration] Aviva Health Declaration introduced text is displayed with ERROR");
    }

    @And("I click on Yes button to question Client confirm understand health declaration?")
    public void iClickOnYesButtonToQuestionClientConfirmedUnderstandHealthDeclaration() {
        journeyAvivaHealthDeclarationPage.selectOptionOfUnderstandHealthDeclarationQuestion("Yes");
    }
}
