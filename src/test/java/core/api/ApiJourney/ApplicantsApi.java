package core.api.ApiJourney;

import core.context.TestContext;
import core.utils.helper.ApplicantsHelper;
import io.restassured.response.Response;

public class ApplicantsApi {
    private TestContext context;
    Response applicantsDetails;

    public ApplicantsApi(TestContext context){
        this.context = context;
        ApplicantsHelper applicantsHelper = new ApplicantsHelper();
        this.applicantsDetails = applicantsHelper.getApplicantsDetails(context.token, context.clientJourneyContext.getQuoteReferenceID());
    }

    /*********************************************************************************
     '  Function Name:    isAnyApplicantHasCancerLast5Years
     '  Purpose:          This function verify that does any applicant have Cancer treatment
     '  Returns:		  true if at least 1 applicant has Cancer treatment, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public Boolean isAnyApplicantHasCancerLast5Years(){
        boolean result = false;
        for(int i = 0; i < context.clientJourneyContext.getAllApplicantsName().size(); i++){
            if (Boolean.parseBoolean(applicantsDetails.jsonPath().get("data["+i+"].data.last_5_years_cancer").toString())){
                result = true;
                break;
            }
        }
        return result;
    }

    /*********************************************************************************
     '  Function Name:    isAnyApplicantHasMentalHealthLast5Years
     '  Purpose:          This function verify that does any applicant have Mental illness treatment
     '  Returns:		  true if at least 1 applicant has Mental illness treatment, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public Boolean isAnyApplicantHasMentalHealthLast5Years(){
        boolean result = false;
        for(int i = 0; i < context.clientJourneyContext.getAllApplicantsName().size(); i++){
            if (Boolean.parseBoolean(applicantsDetails.jsonPath().get("data["+i+"].data.last_5_years_mental_illness").toString())){
                result = true;
                break;
            }
        }
        return result;
    }
}
