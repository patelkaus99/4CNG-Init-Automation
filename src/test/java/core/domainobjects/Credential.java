package core.domainobjects;

public class Credential {

	private String fullName;
	private String userName;
	private String email;
	private String password;

	public Credential() {
	}

	public Credential(String fullName) {
		this.fullName = fullName;
	}

	public void setFullName() {
		this.fullName = fullName;
	}

	public String getFullName() {
		return fullName;
	}

	public void setUserName() {
		this.userName = userName;
	}

	public String getUserName() {
		return userName;
	}

	public void setEmail() {
		this.email = email;
	}

	public String getEmail() {
		return email;
	}

	public void setPassword() {
		this.password = password;
	}

	public String getPassword() {
		return password;
	}

}
