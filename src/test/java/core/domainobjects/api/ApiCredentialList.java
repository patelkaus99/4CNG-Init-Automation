package core.domainobjects.api;

import org.openqa.selenium.NotFoundException;

import java.util.HashMap;

public class ApiCredentialList {
    private ApiCredential[] apiCredentials;

    public void addAllUserRoleNames(ApiCredential[] userSlug) {
        this.apiCredentials = userSlug;
    }

    public HashMap<String, String> getCredentialByParentSlug(String parentSlug){
        HashMap<String, String> account = new HashMap<>();
        for(ApiCredential apiCredential : apiCredentials){
            if(apiCredential.getParentSlug().equals(parentSlug)){
                account.put("email", apiCredential.getEmail());
                account.put("password",apiCredential.getPassword());
                return account;
            }
        }
        throw new NotFoundException("Parent slug: " + parentSlug + " not found");
    }
}
