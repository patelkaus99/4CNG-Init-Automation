package core.utils.helper;

import core.enums.ApiEndPoint;
import core.utils.helper.request.GetHelper;
import core.utils.helper.request.PostHelper;
import io.restassured.response.Response;
import org.json.JSONObject;

public class LoginHelper {

    public Response login(String email, String password){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = ApiEndPoint.API_LOGIN.url;

        header.put("Content-Type", "application/json");
        payload.put("email", email);
        payload.put("password", password);
        payload.put("scope", "4c-api");
        PostHelper postHelper = new PostHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return postHelper.sendRequest();
    }

    public Response selfService(String token){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = ApiEndPoint.API_SELF_SERVICE.url;

        header.put("Content-Type", "application/json");
        cookie.put("token", token);
        GetHelper getHelper = new GetHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return getHelper.sendRequest();
    }

    public Response logout(String token){
        JSONObject header = new JSONObject();
        JSONObject cookie = new JSONObject();
        JSONObject payload = new JSONObject();
        String url = ApiEndPoint.API_LOGOUT.url;

        header.put("Content-Type", "application/json");
        cookie.put("token", token);
        PostHelper postHelper = new PostHelper(header.toMap(),cookie.toMap(),payload.toString(),url);
        return postHelper.sendRequest();
    }
}
