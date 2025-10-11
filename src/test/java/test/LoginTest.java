package test;

import org.testng.annotations.Test;

import base.BaseClass;
import pageObject.LoginPage;

public class LoginTest extends BaseClass {
	
	@Test
	public void verifyLogin()
	{
		  // Create page object for LoginPage and pass driver 
		LoginPage logPage= new LoginPage(driver);
		
		  // Perform login action using valid credentials
		
		logPage.login("user", "12345");
		 System.out.println("Login test Success");
		
	}
	
	

}



/*   public class LoginTest extends BaseClass {

    // 🔹 Step 1: Create an object of the LoginPage
    // 🔹 Step 2: Call login() method with valid credentials

    @Test
    public void verifyLoginWithValidCredentials() {

        // Create page object for LoginPage and pass driver
        LoginPage loginPage = new LoginPage(driver);

        // Perform login action using valid credentials
        loginPage.login("admin", "password123");

        // Add validation or assertion logic here
        System.out.println("Login test executed successfully ✅");
    }
}
     */