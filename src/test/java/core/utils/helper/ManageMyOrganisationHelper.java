package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class ManageMyOrganisationHelper {

    public Response getMyOrganisationSettingSalesPreferencesDetails(String organisationSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_MY_ORGANISATION_SALES_PREFERENCES.url,organisationSlug);

        header.put("Content-Type", "application/json");
        GetHelper getHelper = new GetHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return getHelper.sendRequest();
    }

    public Response getMyOrganisationSettingJourneyDetails(String token,String organisationSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_MY_ORGANISATION_JOURNEY_SETTING.url,organisationSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token", token);
        GetHelper getHelper = new GetHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return getHelper.sendRequest();
    }
}
