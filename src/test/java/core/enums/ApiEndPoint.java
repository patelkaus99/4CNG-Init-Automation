package core.enums;

public enum ApiEndPoint {
    API_LOGIN("/auth/login"),
    API_LOGOUT("/auth/logout"),
    API_SELF_SERVICE("/4c-api/self-service?with[]=settings&with[]=pendingActions"),
    API_QUOTE_STATUS("/4c-api/api-status"),
    API_MY_AGENCY_CODES("/4c-api/%s/%s/agency-codes"),
    API_INHERITED_AGENCY_CODES("/4c-api/%s/%s/inherited-agency-codes"),
    API_SHARE_AGENCY_CODES("/4c-api/%s/%s/shared-agency-codes"),
    API_USER_AGENCY_CODES("/4c-api/%s/%s/user-agency-codes"),
    API_MY_NETWORK_SETTING("/4c-api/networks/%s/settings"),
    API_MY_ORGANISATION_SALES_PREFERENCES("/4c-api/organisations/%s/sales-preferences"),
    API_MY_ORGANISATION_JOURNEY_SETTING("/4c-api/organisations/%s/journey-settings"),
    API_PROVIDER_DETAILS("/4c-api/providers/%s"),
    API_APPLICANTS_DETAILS("4c-api/journeys/%s/applicants?with[]=journeyData"),
    API_CLAIM_HISTORY("/4c-api/journeys/%s/claims-history"),
    API_QUOTATION_SUMMARY("/4c-api/journeys/%s/quotation-summary"),
    API_SUBMIT_TO_PROVIDER("/4c-api/journeys/%s/submit-to-provider");

    public final String url;

    ApiEndPoint(String url) {
        this.url = url;
    }
}
