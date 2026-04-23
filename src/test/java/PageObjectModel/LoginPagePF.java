package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePF {
	
	//1 contructor
	//2 locators
	//3 Action methods
	
	//creating constructor to initialize driver
	WebDriver driver;
	
	LoginPagePF(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locators
	/*
	By txtbox_username = By.xpath("//input[@placeholder='Username']");
	By txtbox_password = By.xpath("//input[@placeholder='Password']");
	By btn_login = By.xpath("//button[normalize-space()='Login']");
	
	*/
	
	
	@FindBy (xpath="//input[@placeholder='Username']")
	WebElement username;
	
	@FindBy (xpath="//input[@placeholder='Password']")
	WebElement password;
	
	@FindBy (xpath="//button[normalize-space()='Login']")
	WebElement loginBtn;
	
	//Action methods
	
	public void setUsername(String uname) {
		username.sendKeys(uname);
	}
	
	public void setPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void clickLogin() {
		loginBtn.click();
	}
}
