package utilities;

import com.github.javafaker.Faker;

public class RandomDataUtility {
	Faker fakerobj=new Faker();
	
	public String randomusername() {
		return fakerobj.name().username();
		
	}
	
	
	public String randompassword() {
		return fakerobj.internet().password();
	}
	
	
	public String randomfullname() {
		return fakerobj.name().fullName();
	}
	
	
	public String randomemail() {
		return fakerobj.internet().emailAddress();
	}
	
	public String randomMobileNumber() {
		return fakerobj.phoneNumber().cellPhone();
		
	}

}
