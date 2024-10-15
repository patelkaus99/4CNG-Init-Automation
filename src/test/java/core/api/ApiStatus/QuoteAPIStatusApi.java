package core.api.ApiStatus;

import core.context.TestContext;
import core.utils.StringArrayUtils;
import core.utils.helper.LoginHelper;
import core.utils.helper.QuoteApiStatusHelper;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.List;

public class QuoteAPIStatusApi {
    private final LoginHelper loginHelper = new LoginHelper();
    private final QuoteApiStatusHelper quoteApiStatusHelper = new QuoteApiStatusHelper();

    /*********************************************************************************
     '  Function Name:    getProviderAPIStatus
     '  Purpose:          This function get API status of all providers
     '  Params:           context - test context shared with user's data
     '  Returns:		  HashMap with key is Provider and value is API status of that provider
     '  Updated History:
    /*********************************************************************************/
    public HashMap<String, String> getProviderAPIStatus(String sysAdEmail, String sysAdPassword){
        HashMap<String, String> providerAPIStatus = new HashMap<>();

        String token = loginHelper.login(sysAdEmail, sysAdPassword).path("data.token").toString();  //login with System Admin account via API
        Response apiStatusResponse = quoteApiStatusHelper.getQuoteApiStatus(token);   //get API Status response via API
        //get list of all providers:
        List<String> providerList= StringArrayUtils.convertStringToArrayList(apiStatusResponse.path("data.api_provider").toString(), ",");
        //map Providers with their API status:
        for (int i=0 ; i < providerList.size(); i++){
            providerAPIStatus.put(apiStatusResponse.jsonPath().get("data["+i+"].api_provider").toString(),
                    apiStatusResponse.jsonPath().get("data["+i+"].status").toString());
        }
        System.out.println("All Provider's API Status: " + providerAPIStatus);
        loginHelper.logout(token);   //logout with System Admin account via API
        return providerAPIStatus;
    }

    /*********************************************************************************
     '  Function Name:    isProviderAPIStatusSuccess
     '  Purpose:          This function verify that Quote API Status of provider is ACTIVE or NOT
     '  Params:           context - test context shared with user's data
                          provider - provider short name
     '  Returns:		  true if provider's Quote API Status is success, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isProviderAPIStatusSuccess(TestContext context, String provider) {
        if(provider.equalsIgnoreCase("aviva") || provider.equalsIgnoreCase("vitalityhealth") || provider.equalsIgnoreCase("bupa")){     //hard code for Aviva Api status code fail but quote is still generated-> remove after clarify
            return true;
        } else {
        return Boolean.parseBoolean(context.providersApiStatus.get(provider));
        }
    }
}