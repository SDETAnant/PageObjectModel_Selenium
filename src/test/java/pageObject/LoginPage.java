package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	// 🔹 Step 1: Declare WebDriver instance
	WebDriver driver;
	
	  // 🔹 Step 2: Locate web elements (using @FindBy annotations)
    // Each locator represents a UI element on the Login page
	@FindBy(id="email")
	WebElement username;
	
	@FindBy(id="pass")
	WebElement password;
	
	@FindBy(name="login")
	WebElement loginbtn;
	
	 // 🔹 Step 3: Create constructor to initialize elements using PageFactory
    // 'this.driver' refers to the current driver instance passed from the test class
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this); // Initializes all @FindBy elements
		
	}
	 // 🔹 Step 4: Create action methods that perform operations on the elements
    // This method performs the login action using username and password
	public void login(String user, String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbtn.click();
		
	}
}




/*
   // 🔹 Step 1: Declare WebDriver instance
    WebDriver driver;

    // 🔹 Step 2: Locate web elements (using @FindBy annotations)
    // Each locator represents a UI element on the Login page

    @FindBy(id = "username")   // Locator for username input field
    WebElement username;

    @FindBy(id = "password")   // Locator for password input field
    WebElement password;

    @FindBy(id = "loginBtn")   // Locator for login button
    WebElement loginBtn;

    // 🔹 Step 3: Create constructor to initialize elements using PageFactory
    // 'this.driver' refers to the current driver instance passed from the test class
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);  // Initializes all @FindBy elements
    }

    // 🔹 Step 4: Create action methods that perform operations on the elements
    // This method performs the login action using username and password
    public void login(String user, String pass) {
        username.sendKeys(user);   // Enter username
        password.sendKeys(pass);   // Enter password
        loginBtn.click();          // Click login button

 */


