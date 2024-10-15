package core.domainobjects;

public class AgencyCode {
    private String fullProviderAndProductName;
    private String providerNameAPI;
    private String productNameAPI;
    private String agencyCode;

    public String getFullProviderAndProductName() {
        return fullProviderAndProductName;
    }

    public void setFullProviderAndProductName(String fullProviderAndProductName) {
        this.fullProviderAndProductName = fullProviderAndProductName;
    }

    public String getProviderNameAPI() {
        return providerNameAPI;
    }

    public void setProviderNameAPI(String providerNameAPI) {
        this.providerNameAPI = providerNameAPI;
    }

    public String getProductNameAPI() {
        return productNameAPI;
    }

    public void setProductNameAPI(String productNameAPI) {
        this.productNameAPI = productNameAPI;
    }

    public String getAgencyCode() {
        return agencyCode;
    }

    public void setAgencyCode(String agencyCode) {
        this.agencyCode = agencyCode;
    }
}