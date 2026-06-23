//User to store information user
public  abstract class  User {
	//instance variable
	private String userName;
	private String email;
	private String phoneNumber;
	private String password;
	
	//Constructor
	public User (String userName,String email, String phoneNumber , String password) {
		this.userName= userName;
		this.email= email;
		this.phoneNumber= phoneNumber;
		this.password=password;
	}
	
	//getter
	public String getUserName() {
			return userName;
	}
		
	public String getEmail() {
			return email;
	}
		
	public String getPhoneNumber() {
			return phoneNumber;
	}
		
	public String getPassword() {
			return password;
	}
	
	
	//setter
	public void setEmail( String email) {
			this.email=email;
	}
		
	public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber= phoneNumber;
	}
		
	public void setPassword(String password) {
			this.password= password;
	}
	


}
