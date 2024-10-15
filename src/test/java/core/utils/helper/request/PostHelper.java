package core.utils.helper.request;

import core.utils.ConfigLoader;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class PostHelper {
    Map<String, Object> cookie, headers;
    Object body;
    String url;
    final RequestSpecification request = RestAssured.given();
    Response response;

    public PostHelper(Map<String, Object> headers, Map<String, Object> cookie, Object body, String url){
        this.headers = headers;
        this.cookie = cookie;
        this.body = body;
        this.url = url;
    }

    public Response sendRequest(){
        request.baseUri(ConfigLoader.getInstance().getApiUrl());
        int count = 0;
        while(count<=2){
            if (this.body.toString().equals("{}")){
                response = this.request.headers(headers).cookies(cookie).when().post(this.url);
            } else {
                response = this.request.headers(headers).cookies(cookie).body(body).when().post(this.url);
            }
            if (response.getStatusCode() == 200){
                break;
            }
            System.out.println("Response fail! Status "+response.getStatusCode());
            count++;
        }
        return response;
    }
}
