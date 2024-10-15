package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class AgencyCodeHelper {

    public Response getMyAgencyCodes(String token, String userRole, String userSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_MY_AGENCY_CODES.url, userRole, userSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }

    public Response getInheritedAgencyCodes(String token, String userRole, String userSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_INHERITED_AGENCY_CODES.url, userRole, userSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }

    public Response getShareAgencyCodes(String token, String userRole, String userSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_SHARE_AGENCY_CODES.url, userRole, userSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }

    public Response getUserAgencyCodes(String token, String userRole, String userSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_USER_AGENCY_CODES.url, userRole, userSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token",token);
        GetHelper getHelper = new GetHelper(header.toMap(), cookie.toMap(), payload.toString(), url);
        return getHelper.sendRequest();
    }
}