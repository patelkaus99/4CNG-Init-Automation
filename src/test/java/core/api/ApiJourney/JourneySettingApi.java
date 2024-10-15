package core.api.ApiJourney;

import core.context.TestContext;
import core.utils.helper.LoginHelper;
import core.utils.helper.ManageMyNetworkHelper;
import core.utils.helper.ManageMyOrganisationHelper;
import io.restassured.response.Response;

import java.util.HashMap;

public class JourneySettingApi {
    private TestContext context;
    private final LoginHelper loginHelper = new LoginHelper();
    private final ManageMyNetworkHelper manageMyNetworkHelper = new ManageMyNetworkHelper();
    private final ManageMyOrganisationHelper manageMyOrganisationHelper = new ManageMyOrganisationHelper();
    Response serviceResponse;
    Response journeySettingDetails;

    public JourneySettingApi(TestContext context){
        this.context = context;
        serviceResponse = loginHelper.selfService(context.token);
    }

    /*********************************************************************************
     '  Function Name:    getCustomConsentText
     '  Purpose:          This function get the custom Consent text of User
     '  Returns:		  Text of User's custom Consent text
     '  Updated History:
    /*********************************************************************************/
    public String getCustomConsentText(){
        String token;
        String customConsentText;
        //Check if user is a member of an organisation:
        if(serviceResponse.path("data.parent") != null){
            //Check if user is a member of a network:
            if(serviceResponse.path("data.parent.parent") != null){
                String networkSlug = serviceResponse.path("data.parent.parent.slug").toString();
                HashMap<String, String> networkAccount = context.apiCredentialList.getCredentialByParentSlug(networkSlug);
                //login with the network account via API and get token:
                token = loginHelper.login(networkAccount.get("email"), networkAccount.get("password")).path("data.token").toString();
                journeySettingDetails = manageMyNetworkHelper.getMyNetworkSettingDetails(token,networkSlug);
            } else {
                String orgSlug = serviceResponse.path("data.parent.slug").toString();
                HashMap<String, String> orgAccount = context.apiCredentialList.getCredentialByParentSlug(orgSlug);
                //login with the organisation account via API and get token:
                token = loginHelper.login(orgAccount.get("email"), orgAccount.get("password")).path("data.token").toString();
                journeySettingDetails = manageMyOrganisationHelper.getMyOrganisationSettingJourneyDetails(token,orgSlug);
            }
            customConsentText = journeySettingDetails.jsonPath().get("data.consent_text").toString().replaceAll("</p>\\s{2,}","\n").replace("<p>","").replace("</p>","");
            loginHelper.logout(token);
        } else {
            customConsentText = "I am authorised and regulated by the Financial Conduct Authority and that means I have the appropriate permissions and training to provide you with advice and make a recommendation.\n" +
                    "The information provided will be used to arrange private medical insurance for yourself and / or any other members to be covered.\n" +
                    "In order to process your application we will need to share your information with the insurer directly. We may also share your information with regulatory bodies or third parties who are providing services to your insurer. By giving us this information about another person you are confirming that they have given you consent to provide the information to us and that they understand how their details will be used.";
        }
        return customConsentText;
    }

    /*********************************************************************************
     '  Function Name:    isSkipAffordableBudget
     '  Purpose:          This function verify that is affordable budget is skip or NOT
     '  Returns:		  true if affordable budget is skip, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public Boolean isSkipAffordableBudget(){
        String orgSlug = serviceResponse.path("data.parent.slug").toString();
        HashMap<String, String> orgAccount = context.apiCredentialList.getCredentialByParentSlug(orgSlug);
        //login with the organisation account via API and get token:
        String token = loginHelper.login(orgAccount.get("email"), orgAccount.get("password")).path("data.token").toString();
        journeySettingDetails = manageMyOrganisationHelper.getMyOrganisationSettingJourneyDetails(token,orgSlug);

        return Boolean.parseBoolean(journeySettingDetails.jsonPath().get("data.skip_affordable_budget").toString());
    }
}
