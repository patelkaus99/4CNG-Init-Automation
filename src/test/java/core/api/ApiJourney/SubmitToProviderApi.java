package core.api.ApiJourney;

import core.context.TestContext;
import core.utils.helper.SubmitToProviderHelper;
import io.restassured.response.Response;

public class SubmitToProviderApi {
    private TestContext context;
    Response policySubmitToProviderDetails;

    public SubmitToProviderApi(TestContext context){
        this.context = context;
        SubmitToProviderHelper submitToProviderHelper = new SubmitToProviderHelper();
        this.policySubmitToProviderDetails = submitToProviderHelper.getPolicySubmitToProviderDetails(context.token, context.clientJourneyContext.getQuoteReferenceID());
    }

    /*********************************************************************************
     '  Function Name:    getPolicyReferenceNumber
     '  Purpose:          This function verify that is affordable budget is skip or NOT
     '  Returns:		  true if affordable budget is skip, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public String getPolicyReferenceNumber(){
        return policySubmitToProviderDetails.jsonPath().get("data.journey.policy.reference").toString();
    }
}
