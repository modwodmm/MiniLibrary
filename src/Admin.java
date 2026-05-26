public class Admin {
	
	private String username;
	private String password;
	private String id;
	
	public Admin(String username, String password, String id) {
		this.username = username;
		this.password = password;
		this.id = id;
	}
	
	public String getUsername() {
		return this.username;
	}
	
	public String getPassword() {
		return this.password;
	}
	
	public String getId() {
		return this.id;
	}
	
	@Override
	public String toString() {
		return this.username + " | " + this.id;
	}

}
