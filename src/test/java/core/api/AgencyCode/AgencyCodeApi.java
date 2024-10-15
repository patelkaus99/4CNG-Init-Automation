package core.api.AgencyCode;

import core.context.TestContext;
import core.utils.helper.AgencyCodeHelper;
import core.utils.helper.LoginHelper;
import io.restassured.response.Response;

import java.util.HashMap;

public class AgencyCodeApi {
    private TestContext context;
    String role;
    Response myAgencyCodeResponse;              //My Agency code tab
    Response inheritedAgencyCodeResponse;       //Shared with me tab
    Response shareAgencyCodeResponse;           //Shared with users tab
    Response userAgencyCodesResponse;           //Assigned to users tab

    public AgencyCodeApi(TestContext context){
        this.context = context;
        LoginHelper loginHelper = new LoginHelper();
        AgencyCodeHelper agencyCodeHelper = new AgencyCodeHelper();
        Response serviceResponse = loginHelper.selfService(context.token);
        this.role = serviceResponse.path("data.role.name").toString();
        String userRole;
        String userSlug;

        //if user role is Org Admin, get all agency code from My Agency code, Inherited Agency code
        if (this.role.equals("ORG_ADMIN")){
            userRole = "organisations";
            userSlug = serviceResponse.path("data.parent.slug").toString();
        } //else if user role is Sales Adviser, get all agency code from My Agency code and Inherited Agency code
        else if(this.role.equals("SALES_ADVISER")){
            userRole = "users";
            userSlug = serviceResponse.path("data.slug").toString();
        } else {
            throw new IllegalStateException("Agency code can only be assigned to Organisation Admin or Sales Adviser. Can not get Agency code from " + this.role);
        }
        this.myAgencyCodeResponse = agencyCodeHelper.getMyAgencyCodes(context.token, userRole, userSlug);
        this.inheritedAgencyCodeResponse = agencyCodeHelper.getInheritedAgencyCodes(context.token, userRole, userSlug);
        if (this.role.equals("ORG_ADMIN")){
            this.shareAgencyCodeResponse = agencyCodeHelper.getShareAgencyCodes(context.token, userRole, userSlug);
            this.userAgencyCodesResponse = agencyCodeHelper.getUserAgencyCodes(context.token, userRole, userSlug);
        }
    }

    /*********************************************************************************
     '  Function Name:    isUserAssignedAgencyCode
     '  Purpose:          This function verify that is user assigned any agency code or NOT
     '  Returns:		  true if the user is assigned at least 1 agency code, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isUserAssignedAgencyCode(){
        if (this.role.equals("ORG_ADMIN")){
            return (!this.myAgencyCodeResponse.path("pagination.totalItems").toString().equals("0") ||          //Verify that My Agency code has any value
                    !this.inheritedAgencyCodeResponse.path("pagination.totalItems").toString().equals("0") ||   //Verify that Inherited Agency code has any value
                    !this.shareAgencyCodeResponse.path("pagination.totalItems").toString().equals("0") ||       //Verify that Shared Agency code has any value
                    !this.userAgencyCodesResponse.path("pagination.totalItems").toString().equals("0"));        //Verify that User Agency code has any value
        } else if (this.role.equals("SALES_ADVISER")){
            return (!this.myAgencyCodeResponse.path("pagination.totalItems").toString().equals("0") ||          //Verify that My Agency code has any value
                    !this.inheritedAgencyCodeResponse.path("pagination.totalItems").toString().equals("0"));   //Verify that Inherited Agency code has any value
        } else {
            throw new IllegalStateException("Agency code can only be assigned to Organisation Admin or Sales Adviser. Can not get Agency code from " + this.role);
        }
    }

    /*********************************************************************************
     '  Function Name:    getProductNameWithActiveAgencyCode
     '  Purpose:          This function get provider's product name and its agency code status (VALID or INVALID)
     '  Returns:		  HashMap with key is provider's product name and value is boolean:
                            - true if assigned Agency code of that product is VALID
                            - false if assigned Agency code of that product is INVALID
     '  Updated History:
    /*********************************************************************************/
    public HashMap<String, Boolean> getProductNameWithActiveAgencyCode(){
        HashMap<String, Boolean> agencyStatusOfProduct = new HashMap<>();
        if (isUserAssignedAgencyCode()){
            //check Agency code from agency-code response
            if (!this.myAgencyCodeResponse.path("pagination.totalItems").toString().equals("0")){
                for (int i=0 ; i < Integer.parseInt(this.myAgencyCodeResponse.path("pagination.totalItems").toString()); i++){
                    if(isAgencyCodeStatusActive(myAgencyCodeResponse, i)){
                        HashMap<String, String> detailOfProductAgency = context.agencyCodeList.getValidAgencyCodeOfProductByProductNameAPI(
                                myAgencyCodeResponse.jsonPath().get("data["+i+"].product").toString());
                        String fullProductName = detailOfProductAgency.get("fullProviderAndProductName");
                        //check if any active agency code of the same product is assigned before
                        if (agencyStatusOfProduct.containsKey(fullProductName)){
                            agencyStatusOfProduct.put(fullProductName, agencyStatusOfProduct.get(fullProductName) || isAgencyCodeValid(myAgencyCodeResponse,i));
                        } else {
                            agencyStatusOfProduct.put(fullProductName, isAgencyCodeValid(myAgencyCodeResponse,i));
                        }
                    }
                }
            }
            //check Agency code from inherited-agency-code response
            if (!this.inheritedAgencyCodeResponse.path("pagination.totalItems").toString().equals("0")){
                for (int i=0 ; i < Integer.parseInt(this.inheritedAgencyCodeResponse.path("pagination.totalItems").toString()); i++){
                    if(isAgencyCodeStatusActive(inheritedAgencyCodeResponse, i)){
                        HashMap<String, String> detailOfProductAgency = context.agencyCodeList.getValidAgencyCodeOfProductByProductNameAPI(
                                inheritedAgencyCodeResponse.jsonPath().get("data["+i+"].product").toString());
                        String fullProductName = detailOfProductAgency.get("fullProviderAndProductName");
                        //check if any active agency code of the same product is assigned before
                        if (agencyStatusOfProduct.containsKey(fullProductName)){
                            agencyStatusOfProduct.put(fullProductName, agencyStatusOfProduct.get(fullProductName) || isAgencyCodeValid(inheritedAgencyCodeResponse,i));
                        } else {
                            agencyStatusOfProduct.put(fullProductName, isAgencyCodeValid(inheritedAgencyCodeResponse,i));
                        }
                    }
                }
            }

            if (this.role.equals("ORG_ADMIN")){
                //check Agency code from shared-agency-codes response
                if (!this.shareAgencyCodeResponse.path("pagination.totalItems").toString().equals("0")){
                    for (int i=0 ; i < Integer.parseInt(this.shareAgencyCodeResponse.path("pagination.totalItems").toString()); i++){
                        if(isAgencyCodeStatusActive(shareAgencyCodeResponse, i)){
                            HashMap<String, String> detailOfProductAgency = context.agencyCodeList.getValidAgencyCodeOfProductByProductNameAPI(
                                    shareAgencyCodeResponse.jsonPath().get("data["+i+"].product").toString());
                            String fullProductName = detailOfProductAgency.get("fullProviderAndProductName");
                            //check if any active agency code of the same product is assigned before
                            if (agencyStatusOfProduct.containsKey(fullProductName)){
                                agencyStatusOfProduct.put(fullProductName, agencyStatusOfProduct.get(fullProductName) || isAgencyCodeValid(shareAgencyCodeResponse,i));
                            } else {
                                agencyStatusOfProduct.put(fullProductName, isAgencyCodeValid(shareAgencyCodeResponse,i));
                            }
                        }
                    }
                }
                //check Agency code from user-agency-codes response
                if (!this.userAgencyCodesResponse.path("pagination.totalItems").toString().equals("0")){
                    for (int i=0 ; i < Integer.parseInt(this.userAgencyCodesResponse.path("pagination.totalItems").toString()); i++){
                        if(isAgencyCodeStatusActive(userAgencyCodesResponse, i)){
                            HashMap<String, String> detailOfProductAgency = context.agencyCodeList.getValidAgencyCodeOfProductByProductNameAPI(
                                    userAgencyCodesResponse.jsonPath().get("data["+i+"].product").toString());
                            String fullProductName = detailOfProductAgency.get("fullProviderAndProductName");
                            //check if any active agency code of the same product is assigned before
                            if (agencyStatusOfProduct.containsKey(fullProductName)){
                                agencyStatusOfProduct.put(fullProductName, agencyStatusOfProduct.get(fullProductName) || isAgencyCodeValid(userAgencyCodesResponse,i));
                            } else {
                                agencyStatusOfProduct.put(fullProductName, isAgencyCodeValid(userAgencyCodesResponse,i));
                            }
                        }
                    }
                }
            }
        }
        return agencyStatusOfProduct;
    }

    /*********************************************************************************
     '  Function Name:    isAgencyCodeValid
     '  Purpose:          This function verify that Agency code from provider's product assigned to user is VALID or NOT
     '  Params:           agencyCodeResponse - response results of agency codes via Api
                          productIndex - index of the product (in agencyCodeResponse) needs to be checked if it is valid or not
     '  Returns:		  true if the assigned Agency code is Valid, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAgencyCodeValid(Response agencyCodeResponse, int productIndex){
        HashMap<String, String> agencyOfProduct = context.agencyCodeList.getValidAgencyCodeOfProductByProductNameAPI(
                agencyCodeResponse.jsonPath().get("data["+productIndex+"].product").toString());
        String validAgencyCode = agencyOfProduct.get("agencyCode");
        String actualAgencyCode = agencyCodeResponse.jsonPath().get("data["+productIndex+"].agency_code").toString();
        return actualAgencyCode.equals(validAgencyCode);
    }

    /*********************************************************************************
     '  Function Name:    isAgencyCodeStatusActive
     '  Purpose:          This function verify that Agency code from provider's product assigned to user is ACTIVE or NOT
     '  Params:           agencyCodeResponse - response results of agency codes via Api
                          productIndex - index of the product (in agencyCodeResponse) needs to be checked if it is active or not
     '  Returns:		  true if the assigned Agency code is Active, otherwise false
     '  Updated History:
    /*********************************************************************************/
    public boolean isAgencyCodeStatusActive(Response agencyCodeResponse, int productIndex) {
        return agencyCodeResponse.jsonPath().get("data["+productIndex+"].status").toString().equals("ACTIVE");
    }
}
