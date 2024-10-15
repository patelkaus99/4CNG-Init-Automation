package core.api.ApiJourney;

import core.context.TestContext;
import core.utils.helper.ClaimHistoryHelper;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

public class ClaimHistoryApi {
    private TestContext context;
    Response claimHistoryDetails;

    public ClaimHistoryApi(TestContext context){
        this.context = context;
        ClaimHistoryHelper claimHistoryHelper = new ClaimHistoryHelper();
        this.claimHistoryDetails = claimHistoryHelper.getClaimHistoryDetails(context.token, context.clientJourneyContext.getQuoteReferenceID());
    }

    /*********************************************************************************
     '  Function Name:    isAny0YearsCovered
     '  Purpose:          This function verify that is any applicant has 0 years covered or NOT
     '  Returns:		  true if at least 1 applicant has 0 years covered, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public Boolean isAny0YearsCovered(){
        List<String> listYearCovered = new ArrayList<>();
        for(int i = 0; i < context.clientJourneyContext.getAllApplicantsName().size(); i++){
        listYearCovered.add(claimHistoryDetails.jsonPath().get("data.journey.applicants["+i+"].data.years_covered").toString());
        }
        return listYearCovered.contains("0");
    }
}
