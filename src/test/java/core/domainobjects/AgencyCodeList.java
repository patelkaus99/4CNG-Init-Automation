package core.domainobjects;

import org.openqa.selenium.NotFoundException;

import java.util.HashMap;

public class AgencyCodeList {
    private AgencyCode[] agencyCodes;

    public void addAllAgencyCodes(AgencyCode[] providerProductName) {
        this.agencyCodes = providerProductName;
    }

    public HashMap<String, String> getValidAgencyCodeOfProductByProductNameAPI(String productName){
        HashMap<String, String> product = new HashMap<>();
        for(AgencyCode agencyCode : agencyCodes){
            if(agencyCode.getProductNameAPI().equalsIgnoreCase(productName)){
                product.put("fullProviderAndProductName", agencyCode.getFullProviderAndProductName());
                product.put("providerNameAPI", agencyCode.getProviderNameAPI());
                product.put("productNameAPI",agencyCode.getProductNameAPI());
                product.put("agencyCode", agencyCode.getAgencyCode());
                return product;
            }
        }
        throw new NotFoundException("Provider Product Name: " + productName + " not found");
    }

    public HashMap<String, String> getValidAgencyCodeOfProductByProviderAndProductName(String fullProviderAndProductName){
        HashMap<String, String> product = new HashMap<>();
        for(AgencyCode agencyCode : agencyCodes){
            if(agencyCode.getFullProviderAndProductName().equals(fullProviderAndProductName)){
                product.put("fullProviderAndProductName", agencyCode.getFullProviderAndProductName());
                product.put("providerNameAPI", agencyCode.getProviderNameAPI());
                product.put("productNameAPI",agencyCode.getProductNameAPI());
                product.put("agencyCode", agencyCode.getAgencyCode());
                return product;
            }
        }
        throw new NotFoundException("Provider Product Name: " + fullProviderAndProductName + " not found");
    }
}
