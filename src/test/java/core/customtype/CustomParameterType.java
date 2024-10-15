package core.customtype;

import core.domainobjects.Credential;
import io.cucumber.java.ParameterType;

public class CustomParameterType {

	/**
	 * .* -> means all are allowed
	 */
	@ParameterType(".*")
	public Credential user_role_name(String name) {

		return new Credential(name.replace("\"", ""));
	}

	@ParameterType(".*")
	public String dashboard_heading(String value){
		return value.replace("\"", "");
	}

}
