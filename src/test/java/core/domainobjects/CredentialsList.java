package core.domainobjects;

import java.util.HashMap;

public class CredentialsList {
    private Credential[] credentials;

    public void addAllUserRoleNames(Credential[] userNames) {
        this.credentials = userNames;
    }

    public HashMap<String, String> getCredentialByUserRoleName(String fullName) throws Exception {
        HashMap<String, String> account = new HashMap<>();
        for(Credential credential : credentials){
            if(credential.getFullName().equals(fullName)){
               account.put("email", credential.getEmail());
               account.put("password",credential.getPassword());
               account.put("fullName", credential.getFullName());
               account.put("userName", credential.getUserName());
               return account;
            }
        }
        throw new Exception("User Role Name: " + fullName + " not found");
    }
}
