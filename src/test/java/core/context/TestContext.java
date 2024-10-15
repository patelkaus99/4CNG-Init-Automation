package core.context;

import java.io.IOException;
import java.util.HashMap;

import core.domainobjects.*;
import core.domainobjects.api.ApiCredential;
import core.domainobjects.api.ApiCredentialList;
import core.domainobjects.journey.*;
import core.domainobjects.journey.statisticobjects.*;
import core.utils.RandomUtils;
import org.openqa.selenium.WebDriver;

import core.utils.JacksonUtils;
import org.testng.asserts.SoftAssert;

public class TestContext {
    public WebDriver driver;
    public Cookies cookies;
    public SoftAssert softAssertion;
    public String platform4cWindow;
    public String clientPortalWindow;
    public String mailtrapWindow;
    public int numberOfCurrentTab;
    public AgencyCodeList agencyCodeList = new AgencyCodeList();
    public CredentialsList credentialsList = new CredentialsList();
    public ApiCredentialList apiCredentialList = new ApiCredentialList();
    public ProvidersAndProductsList providersAndProductsList = new ProvidersAndProductsList();
    public String email;
    public String password;
    public String fullName;
    public String userName;
    public Registration registrationsData;
    public Leads leadDetails;
    public QuickQuote applicantInfoForQuickQuote = new QuickQuote();
    public HashMap<String, String> providersApiStatus;
    public String token;
    public ClientJourneyContext clientJourneyContext = new ClientJourneyContext();
    public UnderwritingTypeName underwritingTypeName;
    public ProviderMappingDictionary providerMappingDictionary;
    public QuotationDefaultItems quotationDefaultItems;
    public UnderwritingSummaryHelperText underwritingSummaryHelperText;
    public MailtrapCredential mailtrapCredential;

    public TestContext() throws IOException {
        cookies = new Cookies();
        cookies.setCookies(new io.restassured.http.Cookies());
        agencyCodeList.addAllAgencyCodes(JacksonUtils.deserializeJson("data/staticdata/agencycode/valid_agency_code.json", AgencyCode[].class));
        credentialsList.addAllUserRoleNames(JacksonUtils.deserializeJson("data/staticdata/logincredentials/credentials.json", Credential[].class));
        apiCredentialList.addAllUserRoleNames(JacksonUtils.deserializeJson("data/staticdata/logincredentials/api_credenditals.json", ApiCredential[].class));
        providersAndProductsList.addAllProvidersAndProductDetails(JacksonUtils.deserializeJson("data/staticdata/providerproduct/providers_and_products_details.json", ProvidersAndProducts[].class));
        registrationsData = (JacksonUtils.deserializeJson("data/registration/org_info_for_registration.json", Registration[].class))[0];
        leadDetails = (JacksonUtils.deserializeJson("data/leadtestdata/lead_detail_template.json", Leads[].class))[RandomUtils.getRandomNumberInRange(0,42)];
        underwritingTypeName = JacksonUtils.deserializeJson("data/staticdata/journey/underwriting_type_name.json", UnderwritingTypeName.class);
        providerMappingDictionary = JacksonUtils.deserializeJson("data/staticdata/journey/quote_comparison_provider_details_mapping.json", ProviderMappingDictionary.class);
        quotationDefaultItems = JacksonUtils.deserializeJson("data/staticdata/journey/default_quotation_summary_items.json", QuotationDefaultItems.class);
        underwritingSummaryHelperText = JacksonUtils.deserializeJson("data/staticdata/journey/underwriting_summary_helper_text.json", UnderwritingSummaryHelperText.class);
        mailtrapCredential = JacksonUtils.deserializeJson("data/mailtrap/mailtrap_credentials.json", MailtrapCredential.class);
    }

    public ClientJourney getClientJourney(){
        String clientJourneyDataFile = "data/journeytestdata/" + clientJourneyContext.getJourneyDataFile();
        ClientJourney clientJourney;
        try{
            clientJourney =  JacksonUtils.deserializeJson(clientJourneyDataFile, ClientJourney.class);
        } catch (Throwable ex){
            ex.printStackTrace();
            throw new RuntimeException("Failed to load json file at "+clientJourneyDataFile);
        }
        return clientJourney;
    }
}
