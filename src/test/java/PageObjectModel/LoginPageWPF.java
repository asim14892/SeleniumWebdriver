package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageWPF {
	
	//1 contructor
	//2 locators
	//3 Action methods
	
	//creating constructor to initialize driver
	WebDriver driver;
	
	LoginPageWPF(WebDriver driver){
		this.driver = driver;
	}
	
	//locators
	By txtbox_username = By.xpath("//input[@placeholder='Username']");
	By txtbox_password = By.xpath("//input[@placeholder='Password']");
	By btn_login = By.xpath("//button[normalize-space()='Login']");
	
	
	//Action methods
	
	public void setUsername(String username) {
		driver.findElement(txtbox_username).sendKeys(username);
	}
	
	public void setPassword(String pwd) {
		driver.findElement(txtbox_password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(btn_login).click();
	}
}
