package core.api.ApiJourney;

import core.context.TestContext;
import core.utils.StringArrayUtils;
import core.utils.helper.QuotationSummaryHelper;
import io.restassured.response.Response;

import java.util.*;

public class QuotationSummaryApi {
    private TestContext context;
    Response quotationSummaryDetails;

    public QuotationSummaryApi(TestContext context){
        this.context = context;
        QuotationSummaryHelper quotationSummaryHelper = new QuotationSummaryHelper();
        this.quotationSummaryDetails = quotationSummaryHelper.getQuotationSummaryDetails(context.token, context.clientJourneyContext.getQuoteReferenceID());
    }

    /*********************************************************************************
     '  Function Name:    isHospitalPreferenceNotMatchedHospitalList
     '  Purpose:          This function verify that is the hospital chosen by user included on the quoted hospital list or NOT
     '  Param:            provider - provider name of the quotation
                          product - product name of the quotation
     '  Returns:		  true if the hospital chosen by user is NOT included on the quoted hospital list, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isHospitalPreferenceNotMatchedHospitalList(String provider, String product){
        String productApi = context.providersAndProductsList.getProductAPIByProviderAndProductName(provider +" - "+ product);      //get product api name of product
        //get list product name of all quotations displayed on Quotation Summary page
        List<String> listProduct = StringArrayUtils.convertStringToArrayList(quotationSummaryDetails.jsonPath().get("data.payload.product_name").toString(),", ");
        int quotationIndex = listProduct.indexOf(productApi);   //get index of quotation want to select in Quotation table

        return Boolean.parseBoolean(quotationSummaryDetails.jsonPath().get("data.payload["+quotationIndex+"].flags.HOSPITAL_PREFERENCE_NOT_MATCHED").toString());
    }

    /*********************************************************************************
     '  Function Name:    isSkipAffordableBudget
     '  Purpose:          This function verify that is affordable budget is skip or NOT
     '  Returns:		  true if affordable budget is skip, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isSkipAffordableBudget(){
        return Boolean.parseBoolean(quotationSummaryDetails.jsonPath().get("data.page.conditionals.skip_affordable_budget").toString());
    }

    /*********************************************************************************
     '  Function Name:    isHospitalPreferenceMatchedHospitalList
     '  Purpose:          This function verify that is the monthly budget of quotation higher than the affordable monthly budget for the client
     '  Param:            provider - provider name of the quotation
                          product - product name of the quotation
     '  Returns:		  true if the monthly budget of quotation is over the affordable monthly budget for the client, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isMonthlyBudgetOver(String provider, String product){
        String productApi = context.providersAndProductsList.getProductAPIByProviderAndProductName(provider +" - "+ product);      //get product api name of product
        //get list product name of all quotations displayed on Quotation Summary page
        List<String> listProduct = StringArrayUtils.convertStringToArrayList(quotationSummaryDetails.jsonPath().get("data.payload.product_name").toString(),", ");
        int quotationIndex = listProduct.indexOf(productApi);   //get index of quotation want to select in Quotation table
        float quotationMonthlyBudget = Float.parseFloat(quotationSummaryDetails.jsonPath().get("data.payload["+quotationIndex+"].monthly_premium").toString());

        return (quotationMonthlyBudget>Float.parseFloat(context.getClientJourney().getAffordableMonthlyBudget()));
    }

    /*********************************************************************************
     '  Function Name:    getProductQuoteDetails
     '  Purpose:          This function get the Hashmap details value of quotes (key is details, value is value - key depending on each product)
     '  Param:            quoteReference - reference of the quotation
     '  Returns:		  Hashmap details value of quotes (key is details, value is value - key depending on each product)
     '  Updated History:
    /*********************************************************************************/
    public HashMap<String, String> getProductQuoteDetails (String quoteReference){
        HashMap<String, String> map = new HashMap<>();
        //get list product reference number of all quotations displayed on Quotation Summary page
        List<String> listProduct = StringArrayUtils.convertStringToArrayList(quotationSummaryDetails.jsonPath().get("data.payload.reference").toString(),", ");
        int quotationIndex = listProduct.indexOf(quoteReference);   //get index of quotation want to select in Quotation table

        List<String> listDetailsId = StringArrayUtils.convertStringToArrayList(quotationSummaryDetails.jsonPath().get("data.payload["+quotationIndex+"].options.id").toString(),", ");
        for (int i=0; i<listDetailsId.size(); i++) {
            map.put(quotationSummaryDetails.jsonPath().get("data.payload["+quotationIndex+"].options.name["+i+"]").toString(), quotationSummaryDetails.jsonPath().get("data.payload["+quotationIndex+"].options.value["+i+"]").toString());
        }

        return map;
    }
}
