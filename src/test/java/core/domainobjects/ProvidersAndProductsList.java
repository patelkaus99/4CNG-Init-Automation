package core.domainobjects;

import org.openqa.selenium.NotFoundException;

import java.util.HashMap;

public class ProvidersAndProductsList {
    private ProvidersAndProducts[] providersAndProducts;

    public void addAllProvidersAndProductDetails(ProvidersAndProducts[] providerProductName) {
        this.providersAndProducts = providerProductName;
    }

    public HashMap<String, String> getDetailsOfProductByProviderAndProductName(String fullProviderAndProductName){
        HashMap<String, String> product = new HashMap<>();
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getFullProviderAndProductName().equals(fullProviderAndProductName)){
                product.put("fullProviderAndProductName", providerAndProduct.getFullProviderAndProductName());
                product.put("providerName", providerAndProduct.getProviderName());
                product.put("productFullName",providerAndProduct.getProductFullName());
                product.put("productShortName",providerAndProduct.getProductShortName());
                product.put("providerAPI", providerAndProduct.getProviderAPI());
                product.put("productAPI", providerAndProduct.getProductAPI());
                return product;
            }
        }
        throw new NotFoundException("Provider - Product: " + fullProviderAndProductName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProviderAndProductFullNameByProductFullName
     '  Purpose:		  This function return full name of provider - product when inputted product's full name
     '  Params:			  productFullName - Product full name
     '  Updated History:
    /*********************************************************************************/
    public String getProviderAndProductFullNameByProductFullName(String productFullName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getProductFullName().equals(productFullName)){
                return providerAndProduct.getFullProviderAndProductName();
            }
        }
        throw new NotFoundException("Product: " + productFullName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProductShortNameByProviderAndProductName
     '  Purpose:		  This function return short name of product when inputted provider and product full name
     '  Params:			  providerAndProductName - Provider and product full name (format: Provider full name - Product full name)
     '  Updated History:
    /*********************************************************************************/
    public String getProductShortNameByProviderAndProductName(String providerAndProductName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getFullProviderAndProductName().equals(providerAndProductName)){
                return providerAndProduct.getProductShortName();
            }
        }
        throw new NotFoundException("Product: " + providerAndProductName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProductShortNameByProductFullName
     '  Purpose:		  This function return short name of product when inputted product's full name
     '  Params:			  productFullName - Product full name
     '  Updated History:
    /*********************************************************************************/
    public String getProductShortNameByProductFullName(String productFullName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getProductFullName().equals(productFullName)){
                return providerAndProduct.getProductShortName();
            }
        }
        throw new NotFoundException("Product: " + productFullName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProviderAPIByProviderAndProductName
     '  Purpose:		  This function return Provider API when inputted provider and product's full name
     '  Params:			  providerAndProductName - Provider and product full name (format: Provider full name - Product full name)
     '  Updated History:
    /*********************************************************************************/
    public String getProviderAPIByProviderAndProductName(String providerAndProductName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getFullProviderAndProductName().equals(providerAndProductName)){
                return providerAndProduct.getProviderAPI();
            }
        }
        throw new NotFoundException("Provider: " + providerAndProductName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProductAPIByProviderAndProductName
     '  Purpose:		  This function return Product API when inputted provider and product's full name
     '  Params:			  providerAndProductName - Provider and product full name (format: Provider full name - Product full name)
     '  Updated History:
    /*********************************************************************************/
    public String getProductAPIByProviderAndProductName(String providerAndProductName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getFullProviderAndProductName().equals(providerAndProductName)){
                return providerAndProduct.getProductAPI();
            }
        }
        throw new NotFoundException("Product: " + providerAndProductName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProviderAPIByProductFullName
     '  Purpose:		  This function return Provider API when inputted product's full name
     '  Params:			  productFullName - Product full name
     '  Updated History:
    /*********************************************************************************/
    public String getProviderAPIByProductFullName(String productFullName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getProductFullName().equals(productFullName)){
                return providerAndProduct.getProviderAPI();
            }
        }
        throw new NotFoundException("Product: " + productFullName + " not found");
    }

    /*********************************************************************************
     '  Function Name:    getProductAPIByProductFullName
     '  Purpose:		  This function return Product API when inputted product's full name
     '  Params:			  productFullName - Product full name
     '  Updated History:
    /*********************************************************************************/
    public String getProductAPIByProductFullName(String productFullName){
        for(ProvidersAndProducts providerAndProduct : providersAndProducts){
            if(providerAndProduct.getProductFullName().equals(productFullName)){
                return providerAndProduct.getProductAPI();
            }
        }
        throw new NotFoundException("Product: " + productFullName + " not found");
    }
}
