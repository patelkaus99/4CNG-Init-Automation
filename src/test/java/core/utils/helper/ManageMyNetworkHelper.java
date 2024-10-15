package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class ManageMyNetworkHelper {

    public Response getMyNetworkSettingDetails(String token,String userSlug){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = String.format(ApiEndPoint.API_MY_NETWORK_SETTING.url,userSlug);

        header.put("Content-Type", "application/json");
        cookie.put("token", token);
        GetHelper getHelper = new GetHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return getHelper.sendRequest();
    }
}
