package core.pages.Registration;

import core.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationSubmitPage extends BasePage {

	private final By registerSubmitPageHeading = By.xpath("//h3[@data-testid='heading_3-h3' and text()='Submit']");

	private final By privacyPolicyAgreeCheckbox = By.xpath("//div[@data-testid='privacy_policy_agreed-checkbox-checkbox']");
	private final By termAndConditionAgreeCheckbox = By.xpath("//div[@data-testid='terms_and_conditions_agreed-checkbox-checkbox']");

	private final By backButton = By.xpath("//button[@type='button']");
	private final By submitButton = By.xpath("//button[@type='submit']");

	public RegistrationSubmitPage(WebDriver driver) {
		super(driver);
	}

	/*********************************************************************************
	 '  Function Name:    isRegistrationSubmitPageDisplayed
	 '  Purpose:          This function returns Registration Submit page that it is DISPLAYED or NOT
	 '  Returns:		  true if all elements of Registration Submit page is displayed, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isRegistrationSubmitPageDisplayed() {
		waitForVisibilityOfElementLocated(registerSubmitPageHeading);
		return (isElementDisplayed(privacyPolicyAgreeCheckbox) &&
				isElementDisplayed(termAndConditionAgreeCheckbox) &&
				isElementDisplayed(submitButton));
	}

	/*********************************************************************************
	 '  Function Name:    isPrivacyPolicyCheckboxEnableToCheck
	 '  Purpose:          verify that Privacy Policy checkbox is enabled to tick or not
	 '  Returns:		  true if Privacy Policy checkbox is enabled to tick, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isPrivacyPolicyCheckboxEnableToCheck(){
		waitForVisibilityOfElementLocated(registerSubmitPageHeading);
		return (findElement(privacyPolicyAgreeCheckbox).isEnabled() && isElementClickable(privacyPolicyAgreeCheckbox));
	}

	/*********************************************************************************
	 '  Function Name:    isTermsAndConditionsCheckboxEnableToCheck
	 '  Purpose:          verify that Terms And Conditions checkbox is enabled to tick or not
	 '  Returns:		  true if Terms And Conditions checkbox is enabled to tick, otherwise false
	 '  Updated History:
	/*********************************************************************************/
	public boolean isTermsAndConditionsCheckboxEnableToCheck(){
		waitForVisibilityOfElementLocated(registerSubmitPageHeading);
		return (findElement(termAndConditionAgreeCheckbox).isEnabled() && isElementClickable(termAndConditionAgreeCheckbox));
	}

	/*********************************************************************************
	 '  Function Name:    clickOnPrivacyPolicyCheckbox
	 '  Purpose:		  tick on Privacy Policy Checkbox
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationSubmitPage clickOnPrivacyPolicyCheckbox(){
		click(privacyPolicyAgreeCheckbox);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickOnTermsAndConditionsCheckbox
	 '  Purpose:		  tick on Terms And Conditions Checkbox
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationSubmitPage clickOnTermsAndConditionsCheckbox(){
		click(termAndConditionAgreeCheckbox);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickOnSubmitButton
	 '  Purpose:		  Click on Submit button at bottom right side of page
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationSubmitPage clickOnSubmitButton(){
		click(submitButton);
		return this;
	}

	/*********************************************************************************
	 '  Function Name:    clickOnTwoCheckboxesAndClickSubmitButton
	 '  Purpose:		  click on all 2 checkboxes on Registration Submit page and click on Submit button
	 '  Params:			  context - test context shared with lead's data
	 '  Updated History:
	/*********************************************************************************/
	public RegistrationSubmitPage clickOnTwoCheckboxesAndClickSubmitButton(){
		clickOnPrivacyPolicyCheckbox();
		clickOnTermsAndConditionsCheckbox();
		clickOnSubmitButton();
		return this;
	}
}
