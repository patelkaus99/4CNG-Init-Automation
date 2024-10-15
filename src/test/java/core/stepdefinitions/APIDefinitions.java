package core.stepdefinitions;

import core.context.TestContext;
import core.api.ApiStatus.QuoteAPIStatusApi;
import core.domainobjects.Credential;
import core.utils.helper.LoginHelper;
import io.cucumber.java.en.Given;

import java.util.HashMap;

public class APIDefinitions {
    private final TestContext context;
    private final LoginHelper loginHelper;
    private final QuoteAPIStatusApi quoteAPIStatusApi;

    public APIDefinitions(TestContext context){
        this.context = context;
        loginHelper = new LoginHelper();
        quoteAPIStatusApi = new QuoteAPIStatusApi();
    }
    @Given("I get Quote Api Status via API with System admin account {user_role_name}")
    public void iGetQuoteApiStatusViaAPI(Credential userRoleName) throws Exception{
        HashMap<String, String> account = context.credentialsList.getCredentialByUserRoleName(userRoleName.getFullName());
        //context.providersApiStatus = quoteAPIStatusApi.getProviderAPIStatus(account.get("email"), account.get("password"));
    }

    @Given("I get the authentication token via API")
    public void iGetAuthenticationTokenViaAPI(){
        context.token = loginHelper.login(context.email, context.password).path("data.token").toString();
    }
}
