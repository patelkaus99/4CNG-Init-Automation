package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class QuoteApiStatusHelper {

    public Response getQuoteApiStatus(String token){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = ApiEndPoint.API_QUOTE_STATUS.url;

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }
}