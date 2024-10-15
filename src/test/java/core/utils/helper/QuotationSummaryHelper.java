package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class QuotationSummaryHelper {

    public Response getQuotationSummaryDetails(String token, String referenceID){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_QUOTATION_SUMMARY.url, referenceID.toLowerCase());

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }
}